---
layout: default
title: Segunda Avaliação
parent: Simulados
has_children: true
nav_order: 2
---

# Simulado: Segunda Avaliação

Este simulado cobre os conteúdos da Segunda Avaliação: JWT, Configuração,
Health, Métricas, Fault Tolerance, Trace/Log e Hibernate/Panache. Use as
questões práticas e teóricas para revisar antes da prova. O material segue o
Quarkus 4.0.2.1 e Java 21 ou superior. O índice completo dos
exercícios de revisão está em
[Exercícios (2 Avaliação)](exercicios-config-observabilidade-jpa.html).
{: .fs-3 }

## Exemplos de Questões Práticas

**1. (JWT)** Escreva um recurso REST em Quarkus cujo endpoint `GET /admin`
só possa ser acessado por usuários com a role `admin`. Use a anotação
apropriada de autorização.
{: .fs-3 }

**2. (JWT)** Mostre como injetar o token recebido e ler o *claim* de e-mail
(ou o *subject*) dentro de um método REST, usando `JsonWebToken` ou `@Claim`.
{: .fs-3 }

**3. (Configuração)** Você precisa ler, no arquivo `application.properties`, o
valor da propriedade `app.mensagem.boasvindas` e exibi-la em um endpoint REST.
Escreva o trecho que injeta a propriedade com `@ConfigProperty` e retorna o
valor.
{: .fs-3 }

**4. (Configuração)** No `application.properties`, configure a URL do *datasource*
com valores diferentes para os perfis `%dev` e `%prod`.
{: .fs-3 }

**5. (Health)** Implemente um *health check* de *readiness* que verifica se um
serviço dependente responde. Se a chamada ao Rest Client falhar, o check deve
retornar `DOWN`; caso contrário, `UP`.
{: .fs-3 }

**6. (Health)** Crie um *liveness check* que sempre retorna `UP` com o nome
`"alive"` e acesse o endpoint correto para visualizá-lo.
{: .fs-3 }

**7. (Métricas)** Você quer monitorar quantas vezes um método é chamado e quanto
tempo ele leva. Escreva um trecho que use `@Counted` e `@Timed` do Micrometer
(ou um `Counter` registrado via `MeterRegistry`) sobre esse método.
{: .fs-3 }

**8. (Métricas)** Você quer monitorar, em tempo real, quantos usuários estão
conectados. Crie o trecho que expõe um `Gauge` chamado `usuarios.ativos` com
esse valor atual.
{: .fs-3 }

**9. (Fault Tolerance)** Anote um método com `@Retry` para no máximo três
novas tentativas, com atraso de 500 ms entre elas.
{: .fs-3 }

**10. (Fault Tolerance)** Um serviço consulta uma API externa que às vezes
demora. Limite a espera a dois segundos com `@Timeout` e, em caso de falha ou
estouro do tempo, devolva uma mensagem alternativa com `@Fallback`.
{: .fs-3 }

**11. (Fault Tolerance)** Configure um `@CircuitBreaker` com
`requestVolumeThreshold = 4`, `failureRatio = 0.5` e `delay = 5000`. Em seguida,
explique em uma frase quando o circuito abre.
{: .fs-3 }

**12. (Trace e Log)** Liste as propriedades mínimas do `application.properties`
para (a) enviar *traces* ao Jaeger via OTLP HTTP na porta `4318`, com
`quarkus.otel.traces.sampler.arg=1.0`, e (b) enviar *logs*
ao Graylog via GELF UDP na porta `12201`.
{: .fs-3 }

**13. (Trace e Log)** Explique, em passos, o fluxo de depuração que usa
Graylog e Jaeger juntos, destacando o papel do `traceId`.
{: .fs-3 }

**14. (Hibernate/Panache)** Crie uma entidade JPA chamada `Produto`, mapeada
com Panache, com os campos `id`, `nome` e `preco`.
{: .fs-3 }

**15. (Hibernate/Panache)** Você tem uma entidade `Pessoa` que estende
`PanacheEntity`. Escreva o trecho para salvar uma nova pessoa com nome "Maria"
e idade 25.
{: .fs-3 }

---

## Exemplos de Questões Teóricas

**1.** Sobre JWT no Quarkus, assinale a alternativa correta.
{: .fs-3 }

* A) Um JWT possui duas partes (cabeçalho e assinatura), separadas por vírgula.
* B) A assinatura do JWT garante a confidencialidade do *payload*, escondendo
  o conteúdo de qualquer leitor.
* C) Com assinatura assimétrica (RSA), o token é assinado com a chave privada e
  verificado com a chave pública.
* D) A anotação `@PermitAll` restringe o acesso apenas a usuários com a role
  `admin`.
{: .fs-3 }

**2.** Quais propriedades são tipicamente necessárias para um serviço Quarkus
**validar** um JWT recebido?
{: .fs-3 }

* A) Apenas `mp.jwt.sign.key.location`.
* B) `mp.jwt.verify.issuer` e `mp.jwt.verify.publickey.location`.
* C) Apenas `quarkus.http.port`.
* D) Nenhuma: a validação ocorre sem configuração.
{: .fs-3 }

**3.** Sobre configurações em Quarkus e SmallRye Config, qual alternativa está
correta?
{: .fs-3 }

* A) Configurações de *build time* podem ser alteradas em tempo de execução sem
  recompilar.
* B) Arquivos YAML não são suportados pelo Quarkus para configuração.
* C) Os perfis padrão incluem `dev`, `test` e `prod`, e podem ser separados com
  o prefixo `%` no `application.properties`.
* D) O *namespace* `quarkus.` pode ser usado livremente para variáveis de
  negócio da aplicação, sem risco de conflito.
{: .fs-3 }

**4.** Em uma aplicação Quarkus, deseja-se definir URLs diferentes de banco para
desenvolvimento, teste e produção. Qual opção está correta?
{: .fs-3 }

* A)

```
profile.dev.database.url=jdbc:postgresql://localhost/devdb
profile.test.database.url=jdbc:postgresql://localhost/testdb
profile.prod.database.url=jdbc:postgresql://localhost/proddb
```

* B)

```
%dev.quarkus.datasource.jdbc.url=jdbc:postgresql://localhost/devdb
%test.quarkus.datasource.jdbc.url=jdbc:postgresql://localhost/testdb
%prod.quarkus.datasource.jdbc.url=jdbc:postgresql://localhost/proddb
```

* C)

```
dev.quarkus.datasource.jdbc.url=jdbc:postgresql://localhost/devdb
test.quarkus.datasource.jdbc.url=jdbc:postgresql://localhost/testdb
prod.quarkus.datasource.jdbc.url=jdbc:postgresql://localhost/proddb
```

* D)

```
quarkus.profile.dev.datasource.url=jdbc:postgresql://localhost/devdb
```
{: .fs-3 }

**5.** Sobre *health checks* no Quarkus (SmallRye Health), assinale a
alternativa correta.
{: .fs-3 }

* A) O endpoint `/q/health/live` verifica se o serviço está pronto para receber
  tráfego (*readiness*).
* B) Para uma verificação de prontidão (*readiness*), usa-se a anotação
  `@Liveness`.
* C) A extensão SmallRye Health não oferece interface web em modo *dev*.
* D) O endpoint `/q/health` retorna, entre outros campos, um campo `checks` com
  as verificações individuais.
{: .fs-3 }

**6.** Qual a diferença prática entre `@Liveness` e `@Readiness`?
{: .fs-3 }

* A) Não há diferença: ambas publicam no mesmo endpoint `/q/metrics`.
* B) `@Liveness` indica se o processo deve ser reiniciado; `@Readiness` indica
  se a instância pode receber tráfego.
* C) `@Readiness` só funciona com banco de dados; `@Liveness` só funciona com
  Rest Client.
* D) `@Liveness` exige Grafana; `@Readiness` exige Prometheus.
{: .fs-3 }

**7.** Sobre métricas com Micrometer no Quarkus, assinale a alternativa correta.
{: .fs-3 }

* A) O Quarkus expõe `/q/metrics` em formato Prometheus, podendo incluir
  métricas da JVM e métricas personalizadas.
* B) As métricas só ficam disponíveis em `/metrics` e exclusivamente em JSON.
* C) Não é possível integrar as métricas a Prometheus ou Grafana.
* D) A extensão de métricas substitui os endpoints `/q/health` e
  `/q/health/ready`.
{: .fs-3 }

**8.** Quando usar um `Gauge` em vez de um `Counter`?
{: .fs-3 }

* A) Quando o valor só pode crescer, como total de pedidos já processados.
* B) Quando o valor sobe e desce, como quantidade de conexões ativas ou itens
  em uma fila.
* C) Apenas para medir duração de métodos REST.
* D) Somente quando a métrica ultrapassar um milhão.
{: .fs-3 }

**9.** Sobre Fault Tolerance (SmallRye), qual afirmação é verdadeira?
{: .fs-3 }

* A) `@Bulkhead` limita a concorrência e não possui fila de espera
  (`waitingTaskQueue`).
* B) `@CircuitBreaker`, depois de abrir, nunca volta a fechar, mesmo com
  sucessos.
* C) `@Fallback` permite invocar um método alternativo se o original falhar; o
  método de *fallback* deve ter a mesma assinatura do original.
* D) `@Timeout` serve apenas para limitar o número de tentativas, não o tempo
  máximo de execução.
{: .fs-3 }

**10.** Considere o código:

```java
@Retry(maxRetries = 3, delay = 500)
@Timeout(2000)
@Fallback(fallbackMethod = "processarPagamentoAlternativo")
public String processarPagamento() {
    return chamadaExterna();
}

public String processarPagamentoAlternativo() {
    return "Pagamento processado via fallback.";
}
```

Assinale a alternativa correta:
{: .fs-3 }

* A) O *fallback* só roda se houver exceção, nunca por estouro de `@Timeout`.
* B) `maxRetries = 3` significa no máximo três novas tentativas após a chamada
  inicial (até quatro execuções no total), com 500 ms entre tentativas.
* C) `@Timeout(2000)` define o intervalo entre as tentativas do `@Retry`.
* D) O *fallback* é chamado antes do `@Retry`, para checar disponibilidade.
{: .fs-3 }

**11.** Com `@CircuitBreaker(requestVolumeThreshold = 4, failureRatio = 0.5,
delay = 5000)`, assinale a alternativa correta:
{: .fs-3 }

* A) O circuito abre na primeira exceção.
* B) O circuito abre quando, em uma janela de quatro chamadas, pelo menos
  metade falhar.
* C) Depois de aberto, o circuito permanece aberto até reiniciar a aplicação.
* D) `@CircuitBreaker` substitui `@Retry` e torna o *retry* desnecessário.
{: .fs-3 }

**12.** Com `@Bulkhead(value = 3, waitingTaskQueue = 2)`, seis requisições
simultâneas chegam ao método. O que ocorre?
{: .fs-3 }

* A) Três executam, duas ficam na fila e a sexta é rejeitada com exceção.
* B) As seis executam juntas, pois o Quarkus ignora limites de concorrência.
* C) Apenas três executam e as demais são descartadas sem erro.
* D) Todas ficam bloqueadas até a primeira terminar.
{: .fs-3 }

**13.** Sobre *trace* e *log* (Jaeger e Graylog), assinale a alternativa
correta.
{: .fs-3 }

* A) Jaeger é uma ferramenta de gerenciamento centralizado de *logs*.
* B) Em Quarkus, para enviar *logs* GELF ao Graylog usa-se a extensão
  `quarkus-logging-gelf`.
* C) O formato GELF não permite campos adicionais além da mensagem básica.
* D) A integração com Jaeger no Quarkus dispensa
  `quarkus.otel.service.name`.
{: .fs-3 }

**14.** Analise as afirmações:

I. O Jaeger rastreia requisições entre serviços e mostra a cadeia de chamadas
e os tempos.

II. O Graylog armazena *logs* estruturados e pode receber mensagens GELF.

III. `quarkus.otel.service.name` define o nome do serviço exibido no Jaeger.

IV. O Jaeger é responsável por coletar e armazenar os *logs* da aplicação em
JSON.

Quais estão corretas?
{: .fs-3 }

* A) Apenas I e II
* B) Apenas I, II e III
* C) Apenas II e IV
* D) Todas
{: .fs-3 }

**15.** Qual sequência descreve o fluxo típico de depuração com Graylog e
Jaeger?
{: .fs-3 }

* A) Jaeger → senha `admin` → Elasticsearch → causa
* B) *Log* → `traceId` → *trace* no Jaeger → causa
* C) Prometheus → `Gauge` → `Counter` → causa
* D) Docker → MongoDB → Kafka → causa
{: .fs-3 }

**16.** Sobre Panache no Quarkus, assinale a alternativa correta:
{: .fs-3 }

* A) O Panache elimina a necessidade de `@Entity`.
* B) Ao estender `PanacheEntityBase` (em vez de `PanacheEntity`), é preciso
  definir manualmente o identificador com `@Id` e `@GeneratedValue`.
* C) O método `findAll()` sempre devolve uma `List` e não permite paginação.
* D) O Panache aceita apenas parâmetros posicionais, nunca parâmetros nomeados.
{: .fs-3 }

**17.** O que é o Panache no Quarkus?
{: .fs-3 }

* A) Uma ferramenta para desenhar interfaces gráficas.
* B) Um *framework* de autenticação de usuários.
* C) Uma camada que simplifica o uso do Hibernate ORM e facilita o acesso ao
  banco.
* D) Um servidor web integrado ao Quarkus.
{: .fs-3 }

**18.** Para que serve `@Timeout` em um método?
{: .fs-3 }

* A) Definir o tempo máximo de execução antes de interromper a chamada.
* B) Repetir automaticamente a operação quando ocorre erro.
* C) Colocar o método em espera antes de executar.
* D) Medir a duração e gravá-la automaticamente no Graylog.
{: .fs-3 }

**19.** Após várias execuções de um método com
`@CircuitBreaker(requestVolumeThreshold = 6, failureRatio = 0.5, delay = 3000)`,
houve quatro falhas e dois sucessos na janela de seis chamadas. O que ocorre?
{: .fs-3 }

* A) O circuito permanece fechado e todas as chamadas seguem normais.
* B) O circuito fica permanentemente fechado, independentemente das falhas.
* C) O circuito abre e bloqueia novas chamadas pelo período de `delay`
  (3 segundos).
* D) O circuito só abre se as seis chamadas falharem.
{: .fs-3 }

**20.** Qual o objetivo principal do *tracing* distribuído?
{: .fs-3 }

* A) Aumentar automaticamente o desempenho em tempo de execução.
* B) Armazenar *logs* de banco apenas em arquivos locais.
* C) Impedir que falhas sejam registradas nos *logs*.
* D) Registrar e acompanhar o caminho completo de uma requisição entre
  serviços.
{: .fs-3 }

---

### Gabarito (teóricas)

| Questão | Resposta |
|---------|----------|
| 1 | C |
| 2 | B |
| 3 | C |
| 4 | B |
| 5 | D |
| 6 | B |
| 7 | A |
| 8 | B |
| 9 | C |
| 10 | B |
| 11 | B |
| 12 | A |
| 13 | B |
| 14 | B |
| 15 | B |
| 16 | B |
| 17 | C |
| 18 | A |
| 19 | C |
| 20 | D |

<center>
<a href="https://rpmhub.dev" target="_blank"><img src="../../imgs/logo.png" alt="Rodrigo Prestes Machado" width="3%" height="3%" border=0 style="border:0; text-decoration:none; outline:none"></a><br/>
<a rel="license" href="http://creativecommons.org/licenses/by/4.0/">CC BY 4.0 DEED</a>
</center>
