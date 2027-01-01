---
layout: default
title: Trace e Log
parent: Micro Serviços Intermediário
nav_order: 12
---

# Trace e Log

<center>
    <iframe src="https://pw2.rpmhub.dev/topicos/logging/slides/index.html#/"
        title="Trace e Log" width="90%" height="500" style="border:none;">
    </iframe>
</center>

Imagine um checkout em que a requisição do usuário passa pela API Gateway,
depois pela autenticação, pelos pedidos, pelo pagamento e pelo estoque. Se a
compra falha ou demora demais, a pergunta prática é: **onde** o problema
aconteceu e **o que** exatamente ocorreu em cada ponto?
{: .fs-3 }

Duas ferramentas respondem perguntas diferentes:

| Ferramenta | Pergunta que responde | Exemplo |
|------------|----------------------|---------|
| **Trace** (Jaeger) | Qual o caminho da requisição e onde está o gargalo? | "O checkout demorou 2 s porque o serviço de pagamento levou 1,8 s" |
| **Log** (Graylog) | O que aconteceu em cada ponto? | "Pedido #1234 rejeitado: saldo insuficiente" |

Neste tutorial você configura o [Jaeger](https://www.jaegertracing.io) para
*trace* distribuído e o [Graylog](https://www.graylog.org) para centralizar
*logs*, ambos integrados a um projeto Quarkus. Ao final, você liga as duas
visões pelo `traceId`.
{: .fs-3 }

## O que você vai aprender

Ao final deste material, você será capaz de:

1. Explicar a diferença entre *trace*, *span* e *log* em sistemas distribuídos.
1. Subir o Jaeger e o Graylog com Docker Compose.
1. Configurar um projeto Quarkus para enviar *traces* e *logs* a essas ferramentas.
1. Correlacionar *logs* e *traces* pelo `traceId` em um fluxo de depuração.

---

## Conceitos essenciais

Antes de abrir o Docker, fixe quatro ideias. Elas aparecem o tempo todo nas
interfaces do Jaeger e do Graylog.
{: .fs-3 }

### Trace

Um *trace* é o registro completo de uma requisição, da entrada à resposta.
Pense nele como o raio X de um pedido: mostra por quais serviços a requisição
passou e quanto tempo cada etapa levou.
{: .fs-3 }

### Span

Um *span* é cada etapa dentro de um *trace*. No checkout, por exemplo, um
*trace* pode ter *spans* para "validar carrinho", "reservar estoque" e
"processar pagamento". A soma dos *spans* forma o *trace*.
{: .fs-3 }

### Log

Um *log* é uma mensagem textual registrada em um ponto específico da aplicação.
Diferente do *trace*, o *log* descreve **o que aconteceu** (erro, aviso, evento
de negócio). Ele não precisa medir o tempo de cada etapa, embora possa
acompanhar um `traceId`.
{: .fs-3 }

### traceId

O `traceId` é o identificador que amarra *logs* e *traces*. Com ele, você sai
da mensagem de erro no Graylog e abre o mesmo fluxo visual no Jaeger.
{: .fs-3 }

```
Requisição do usuário
        │
        ▼
   ┌─────────┐     ┌─────────┐     ┌─────────┐
   │ API     │────▶│ Pedidos │────▶│ Pagamento│
   └─────────┘     └─────────┘     └─────────┘
        │               │               │
     span 1          span 2          span 3
        └───────────────┴───────────────┘
                    = 1 trace
```

**Resumo rápido:** o Jaeger responde *onde* e *quanto tempo*; o Graylog
responde *o que* aconteceu; o `traceId` liga as duas respostas.
{: .fs-3 }

---

## Jaeger: rastreamento distribuído

O Jaeger nasceu na Uber, foi inspirado no [Dapper](https://research.google/pubs/pub36356/)
e no [OpenZipkin](https://zipkin.io/), e implementa a especificação
[OpenTelemetry](https://opentelemetry.io/). Ele coleta *spans* de cada serviço
e monta o fluxo completo da requisição.
{: .fs-3 }

### Para que serve na prática

* Rastrear requisições entre serviços
* Visualizar o fluxo de trabalho (diagrama de *spans*)
* Analisar desempenho e achar gargalos
* Guardar e buscar *traces* históricos
* Integrar com OpenTelemetry e outras ferramentas de observabilidade

### Pontos de atenção

Como toda ferramenta de observabilidade, o Jaeger tem custos:

* **Overhead:** coletar *spans* consome CPU e memória.
* **Armazenamento:** *traces* acumulam dados ao longo do tempo.
* **Curva de aprendizado:** interpretar *traces* exige prática.

Em desenvolvimento e homologação o impacto costuma ser aceitável. Em produção,
a prática comum é usar *sampling* (amostragem) para reduzir o volume de
*traces* coletados.
{: .fs-3 }

### Passo 1: subir o Jaeger com Docker Compose

Crie um arquivo `docker-compose.yml` com o conteúdo abaixo:
{: .fs-3 }

```yml
version: '3.9'
services:

  jaeger:
    image: jaegertracing/all-in-one:latest
    ports:
      - "16686:16686" # Jaeger UI
      - "14268:14268" # Receive legacy OpenTracing traces, optional
      - "4317:4317"   # OTLP gRPC receiver
      - "4318:4318"   # OTLP HTTP receiver (padrão do Quarkus 4)
      - "14250:14250" # Receive from external otel-collector, optional
    environment:
      - COLLECTOR_OTLP_ENABLED=true
```

No diretório do arquivo, execute:

```bash
docker-compose up -d
```

Para parar e remover os contêineres:

```bash
docker-compose down
```

Abra o navegador em `http://localhost:16686`. Nessa interface você busca
*traces* por serviço, operação e duração.
{: .fs-3 }

### Passo 2: configurar o Jaeger no Quarkus

**2.1. Adicione a extensão OpenTelemetry**
{: .fs-3 }

```bash
./mvnw quarkus:add-extension -Dextensions='opentelemetry'
```

Ou no `pom.xml`:

```xml
<dependency>
    <groupId>io.quarkus</groupId>
    <artifactId>quarkus-opentelemetry</artifactId>
</dependency>
```

**2.2. Configure o `application.properties`**
{: .fs-3 }

```properties
quarkus.otel.service.name=myservice
quarkus.otel.exporter.otlp.traces.endpoint=http://localhost:4318
quarkus.otel.traces.sampler.arg=1.0
quarkus.log.console.format=%d{HH:mm:ss} %-5p traceId=%X{traceId}, parentId=%X{parentId}, spanId=%X{spanId}, sampled=%X{sampled} [%c{2.}] (%t) %s%e%n
```

O que cada linha faz:

| Propriedade | Função |
|-------------|--------|
| `quarkus.otel.service.name` | Nome do serviço exibido no Jaeger (ex.: `myservice`) |
| `quarkus.otel.exporter.otlp.traces.endpoint` | Endereço do coletor OTLP HTTP do Jaeger (`localhost:4318`) |
| `quarkus.otel.traces.sampler.arg` | Fração de *traces* coletados. No Quarkus 4 o padrão é `0.1`; na aula usamos `1.0` |
| `quarkus.log.console.format` | Inclui `traceId` e `spanId` nos *logs* do console |

No Quarkus 4 o protocolo OTLP padrão é `http/protobuf` na porta 4318. Para
manter gRPC, use `quarkus.otel.exporter.otlp.traces.protocol=grpc` e a porta
4317. Métricas e *logs* do OpenTelemetry ficam habilitados por padrão.
{: .fs-3 }

A linha do formato de *log* é a ponte entre as duas ferramentas: ela permite correlacionar
um *log* no console (ou no Graylog) com o *trace* correspondente no Jaeger.
{: .fs-3 }

**2.3. Teste**
{: .fs-3 }

1. Inicie o Jaeger (`docker-compose up -d`).
1. Execute o projeto Quarkus (`./mvnw quarkus:dev`).
1. Faça algumas requisições HTTP à aplicação.
1. Abra `http://localhost:16686`, selecione o serviço `myservice` e clique em
   **Find Traces**.

Você deve ver *traces* listados com a duração de cada requisição e os *spans*
internos.
{: .fs-3 }

---

## Graylog: centralização de logs

Enquanto o Jaeger mostra *onde* e *quanto tempo*, o Graylog responde *o que
aconteceu*. Ele coleta *logs* de várias fontes (aplicações, sistema operacional,
rede), armazena em um índice pesquisável e oferece interface web para busca,
alertas e *dashboards*.
{: .fs-3 }

### Para que serve na prática

* Coletar *logs* de múltiplas fontes
* Buscar e filtrar na interface web
* Disparar alertas quando eventos importantes ocorrem
* Montar gráficos e métricas derivadas dos *logs*
* Integrar com Kafka, Prometheus e outras ferramentas

### Pontos de atenção

* **Configuração inicial:** exige Elasticsearch, MongoDB e ajuste de *inputs*.
* **Consumo de recursos:** Elasticsearch e Graylog demandam memória.
* **Conhecimento técnico:** filtros, *pipelines* e alertas exigem prática.

Para aprendizado local, o `docker-compose` abaixo é suficiente.
{: .fs-3 }

### Passo 1: subir o Graylog com Docker Compose

```yml
services:
  elasticsearch:
    image: docker.elastic.co/elasticsearch/elasticsearch:7.10.2
    ports:
      - "9200:9200"
    environment:
      ES_JAVA_OPTS: "-Xms512m -Xmx512m"
      discovery.type: "single-node"
    networks:
      - graylog

  mongo:
    image: mongo:6.0
    networks:
      - graylog

  graylog:
    image: graylog/graylog:5.1
    ports:
      - "9000:9000"   # Interface web
      - "12201:12201/udp" # GELF UDP
      - "1514:1514"   # GELF TCP
    environment:
      GRAYLOG_HTTP_EXTERNAL_URI: "http://127.0.0.1:9000/"
      GRAYLOG_PASSWORD_SECRET: "forpasswordencryption"
      GRAYLOG_ROOT_PASSWORD_SHA2: "8c6976e5b5410415bde908bd4dee15dfb167a9c873fc4bb8a81f6f2ab448a918"
    networks:
      - graylog
    depends_on:
      - elasticsearch
      - mongo

networks:
  graylog:
    driver: bridge
```

Execute `docker-compose up -d` e acesse `http://localhost:9000`.
{: .fs-3 }

* **Usuário:** `admin`
* **Senha:** `admin`

### Passo 2: criar um input GELF

O Graylog precisa de um *input*: uma porta de entrada que define como os *logs*
chegam. Vamos usar **GELF UDP** na porta `12201`.
{: .fs-3 }

**Opção A: pela interface web**
{: .fs-3 }

1. Acesse `http://localhost:9000` e faça login.
1. Vá em **System → Inputs**.
1. Selecione **GELF UDP** e clique em **Launch new input**.
1. Defina a porta `12201` e salve.

**Opção B: via linha de comando**
{: .fs-3 }

```sh
curl -H "Content-Type: application/json" \
     -H "Authorization: Basic YWRtaW46YWRtaW4=" \
     -H "X-Requested-By: curl" \
     -X POST \
     -d '{"title":"Application log input","configuration":{"recv_buffer_size":262144,"bind_address":"0.0.0.0","port":12201,"decompress_size_limit":8388608},"type":"org.graylog2.inputs.gelf.udp.GELFUDPInput","global":true}' \
     http://localhost:9000/api/system/inputs
```

### O que é GELF?

**GELF** (*Graylog Extended Log Format*) é um formato JSON que estrutura os
*logs* com campos extras: nível, host, *timestamp* e campos customizados. Isso
facilita buscas como "todos os erros do serviço X nas últimas 2 horas".
{: .fs-3 }

### Passo 3: configurar o Graylog no Quarkus

**3.1. Adicione a extensão GELF**
{: .fs-3 }

```bash
./mvnw quarkus:add-extension -Dextensions='logging-gelf'
```

Ou no `pom.xml`:

```xml
<dependency>
    <groupId>io.quarkus</groupId>
    <artifactId>quarkus-logging-gelf</artifactId>
</dependency>
```

**3.2. Configure o `application.properties`**
{: .fs-3 }

```properties
quarkus.log.handler.gelf.enabled=true
quarkus.log.handler.gelf.host=localhost
quarkus.log.handler.gelf.port=12201
```

Com isso, o Quarkus envia *logs* em formato GELF para o Graylog na porta
`12201`.
{: .fs-3 }

**3.3. Teste**
{: .fs-3 }

1. Confirme que o Graylog está rodando e que o *input* GELF UDP está ativo.
1. Execute o projeto Quarkus.
1. Faça requisições à aplicação.
1. No Graylog, vá em **Search** e busque por mensagens recentes.

Você deve ver os *logs* da aplicação aparecendo em tempo real.
{: .fs-3 }

---

## Colocando tudo junto

Para observabilidade completa em desenvolvimento, use Jaeger e Graylog ao
mesmo tempo. A configuração combinada no `application.properties` fica assim:
{: .fs-3 }

```properties
# Jaeger (trace)
quarkus.otel.service.name=myservice
quarkus.otel.exporter.otlp.traces.endpoint=http://localhost:4318
quarkus.otel.traces.sampler.arg=1.0

# Graylog (log)
quarkus.log.handler.gelf.enabled=true
quarkus.log.handler.gelf.host=localhost
quarkus.log.handler.gelf.port=12201

# Correlacionar logs com traces
quarkus.log.console.format=%d{HH:mm:ss} %-5p traceId=%X{traceId}, parentId=%X{parentId}, spanId=%X{spanId}, sampled=%X{sampled} [%c{2.}] (%t) %s%e%n
```

### Fluxo de depuração típico

1. Um usuário reporta lentidão no checkout.
1. Você busca no **Graylog** por erros ou avisos recentes.
1. Copia o `traceId` de um *log* suspeito.
1. Cola o `traceId` no **Jaeger** e visualiza qual *span* demorou mais.
1. Com o serviço identificado, volta ao código ou aos *logs* daquele *span*.

Esse fluxo (**log → traceId → trace → causa**) é o padrão mais usado em
produção para depurar microsserviços.
{: .fs-3 }

### Checklist rápido

| Etapa | Jaeger | Graylog |
|-------|--------|---------|
| Docker Compose rodando | `docker-compose up -d` | `docker-compose up -d` |
| Interface acessível | `http://localhost:16686` | `http://localhost:9000` |
| Extensão Quarkus | `quarkus-opentelemetry` | `quarkus-logging-gelf` |
| Porta de comunicação | `4318` (OTLP HTTP) | `12201` (GELF UDP) |
| Verificação | *Traces* aparecem após requisições HTTP | *Logs* aparecem em Search |

---

## Colocando tudo em prática: exercícios de fixação 🎯

Estes exercícios são propositalmente fáceis e em sequência. Faça um de cada vez
e confira o resultado esperado antes de avançar.
{: .fs-3 }

### Exercício 1: seu primeiro *trace* no Jaeger 🟢

**Objetivo:** subir o Jaeger, configurar o Quarkus e ver um *trace* na interface.
{: .fs-3 }

**Passo 1:** com o `docker-compose.yml` do Jaeger deste tutorial, execute:
{: .fs-3 }

```bash
docker-compose up -d
```

Confirme a UI em `http://localhost:16686`.
{: .fs-3 }

**Passo 2:** em um projeto Quarkus, adicione a extensão e as propriedades:
{: .fs-3 }

```bash
./mvnw quarkus:add-extension -Dextensions='opentelemetry'
```

```properties
quarkus.otel.service.name=myservice
quarkus.otel.exporter.otlp.traces.endpoint=http://localhost:4318
quarkus.otel.traces.sampler.arg=1.0
```

**Passo 3:** inicie a aplicação e faça duas requisições a um endpoint existente
(por exemplo `GET /hello`):
{: .fs-3 }

```bash
./mvnw quarkus:dev
curl http://localhost:8080/hello
curl http://localhost:8080/hello
```

**Teste:** em `http://localhost:16686`, selecione o serviço `myservice` e clique
em **Find Traces**.
{: .fs-3 }

**Resultado esperado:** pelo menos dois *traces* listados, cada um com duração
e *spans* da requisição HTTP.
{: .fs-3 }

---

### Exercício 2: *logs* com `traceId` no console 🧾

**Objetivo:** fazer o console do Quarkus imprimir `traceId` e `spanId` em cada
linha de *log*, para correlacionar com o Jaeger.
{: .fs-3 }

**Passo 1:** complete o `application.properties` com o formato de *log*:
{: .fs-3 }

```properties
quarkus.otel.service.name=myservice
quarkus.otel.exporter.otlp.traces.endpoint=http://localhost:4318
quarkus.otel.traces.sampler.arg=1.0
quarkus.log.console.format=%d{HH:mm:ss} %-5p traceId=%X{traceId}, parentId=%X{parentId}, spanId=%X{spanId}, sampled=%X{sampled} [%c{2.}] (%t) %s%e%n
```

**Passo 2:** reinicie o Quarkus em modo *dev* e faça uma requisição:
{: .fs-3 }

```bash
curl http://localhost:8080/hello
```

**Teste:** observe o terminal do Quarkus.
{: .fs-3 }

**Resultado esperado:** cada linha de *log* gerada durante a requisição contém
algo como `traceId=...` e `spanId=...` (valores hexadecimais não vazios).
{: .fs-3 }

**Desafio opcional:** copie o `traceId` do console e cole na busca do Jaeger.
Você deve abrir exatamente o *trace* daquela requisição.
{: .fs-3 }

---

### Exercício 3: enviar *logs* para o Graylog 📡

**Objetivo:** subir o Graylog, criar o *input* GELF UDP e ver *logs* da aplicação
na busca.
{: .fs-3 }

**Passo 1:** com o `docker-compose.yml` do Graylog deste tutorial, execute:
{: .fs-3 }

```bash
docker-compose up -d
```

Acesse `http://localhost:9000` com usuário `admin` e senha `admin`. Crie um
*input* **GELF UDP** na porta `12201` (pela UI ou pelo `curl` do tutorial).
{: .fs-3 }

**Passo 2:** adicione a extensão e as propriedades no Quarkus:
{: .fs-3 }

```bash
./mvnw quarkus:add-extension -Dextensions='logging-gelf'
```

```properties
quarkus.log.handler.gelf.enabled=true
quarkus.log.handler.gelf.host=localhost
quarkus.log.handler.gelf.port=12201
```

**Passo 3:** reinicie a aplicação e faça requisições:
{: .fs-3 }

```bash
curl http://localhost:8080/hello
```

**Teste:** no Graylog, abra **Search** e busque mensagens recentes.
{: .fs-3 }

**Resultado esperado:** *logs* da aplicação Quarkus aparecem no Graylog em tempo
quase real.
{: .fs-3 }

---

### Exercício 4: o fluxo completo de depuração 🔗

**Objetivo:** praticar o caminho **log → traceId → trace**, usando Jaeger e
Graylog juntos.
{: .fs-3 }

**Antes de começar:** conclua os exercícios 1, 2 e 3, com as propriedades
combinadas da seção "Colocando tudo junto".
{: .fs-3 }

**Passo 1:** faça uma requisição e localize no Graylog (ou no console) um *log*
que contenha `traceId`.
{: .fs-3 }

**Passo 2:** copie esse `traceId` e cole na busca do Jaeger
(`http://localhost:16686`).
{: .fs-3 }

**Teste:** compare a mensagem de *log* com o diagrama de *spans*.
{: .fs-3 }

**Resultado esperado:** o *trace* aberto no Jaeger corresponde à mesma
requisição do *log*. Você consegue apontar o serviço e o *span* relacionados
àquela mensagem.
{: .fs-3 }

---

### Exercício 5: conferir a amostragem da aula 🎲

**Objetivo:** garantir que o Jaeger recebe todos os *traces* durante a prática.
{: .fs-3 }

**Passo 1:** confirme no `application.properties`:
{: .fs-3 }

```properties
quarkus.otel.exporter.otlp.traces.endpoint=http://localhost:4318
quarkus.otel.traces.sampler.arg=1.0
```

**Passo 2:** faça cinco requisições a `GET /hello` e abra o Jaeger.
{: .fs-3 }

**Resultado esperado:** os cinco *traces* aparecem no serviço `myservice`.
Sem `sampler.arg=1.0`, o Quarkus 4 coleta só cerca de 10% das requisições.
{: .fs-3 }

💡 Se os cinco exercícios funcionaram, você já pratica o essencial de
observabilidade com *trace* e *log* no Quarkus: coletar, visualizar e
correlacionar.
{: .fs-3 }

---

## Teste seus conhecimentos 🧠

<center>
    <iframe src="https://pw2.rpmhub.dev/topicos/logging/questions.html"
        title="Trace e Log"
        width="90%" height="500"
        style="border:none;">
    </iframe>
</center>

## Referências 📚

* Alex Soto Bueno; Jason Porter; [Quarkus Cookbook: Kubernetes-Optimized Java Solutions.](https://www.amazon.com.br/gp/product/B08D364VMD/ref=as_li_tl?ie=UTF8&camp=1789&creative=9325&creativeASIN=B08D364VMD&linkCode=as2&tag=rpmhub-20&linkId=2f82a4bb959a1797ec9791e0af68d1af) Editora: O'Reilly Media, 2020.

* Using OpenTelemetry. Disponível em: [https://quarkus.io/guides/opentelemetry](https://quarkus.io/guides/opentelemetry)

* Centralized Log Management. Disponível em: [https://quarkus.io/guides/centralized-log-management](https://quarkus.io/guides/centralized-log-management)

* Jaeger. Disponível em: [https://www.jaegertracing.io](https://www.jaegertracing.io)

* Graylog. Disponível em: [https://www.graylog.org](https://www.graylog.org)

<center>
    <a href="https://rpmhub.dev" target="blanck"><img src="../../imgs/logo.png" alt="Rodrigo Prestes Machado" width="3%" height="3%" border=0 style="border:0; text-decoration:none; outline:none"></a>
    <br/>
    <a rel="license" href="http://creativecommons.org/licenses/by/4.0/">CC BY 4.0 DEED</a>
</center>
