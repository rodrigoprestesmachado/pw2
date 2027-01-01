---
layout: default
title: Programação Reativa
nav_order: 9
---

# Programação Reativa

<center>
    <iframe src="https://pw2.rpmhub.dev/topicos/reactive/slides/index.html#/" title="Programação Reativa" width="90%" height="500" style="border:none;"></iframe>
</center>

No Quarkus 4.0.2.1, a programação reativa é um jeito de desenvolver
aplicações sem bloquear a thread até o fim de cada chamada. O processamento
é assíncrono, não bloqueante e orientado a eventos.
{: .fs-3 }

Em um modelo tradicional (baseado em servlets), cada requisição ocupa uma thread
até que tudo seja concluído. Isso limita a escalabilidade, porque o servidor
precisa de muitas threads e memória para lidar com várias conexões ao mesmo
tempo.
{: .fs-3 }

<img src="img/blocking-threads.png" alt="Blocking Threads" width="60%" height="60%">

O Quarkus adota um modelo reativo usando o Vert.x 5 como motor. Esse motor
funciona com loops de eventos (event loops), que processam as requisições sem
criar uma thread para cada conexão. No Vert.x 5, a API de callbacks foi
removida; os exemplos desta página usam Mutiny, e não a API direta do Vert.x.
O Hibernate Reactive do Quarkus 4 é a série 5.1.
{: .fs-3 }

<img src="img/reactive-thread.png" alt="Reactive Threads" width="60%" height="60%">

Em vez de devolver imediatamente o resultado, os métodos retornam tipos reativos,
como:
{: .fs-3 }

* `Uni<T>` representa um único resultado futuro.
* `Multi<T>` representa um fluxo (stream) de vários elementos ao longo do tempo.
{: .fs-3 }

Como não há bloqueio de threads, é possível atender milhares de conexões
simultâneas consumindo menos memória e CPU.
{: .fs-3 }

## Vert.x

O Quarkus é construído sobre o Eclipse Vert.x, que fornece um ***event loop***
baseado em epoll (no Linux) ou kqueue (em BSD/macOS). Cada event
loop thread é capaz de gerenciar milhares de conexões concorrentes sem
criar uma thread para cada cliente.
{: .fs-3 }

Uma boa analogia é imaginar uma telefonista: ela não conversa com todos os
clientes ao mesmo tempo, mas atende a ligação, anota a solicitação e encaminha
para o destino correto. Assim, pode lidar com um grande volume de chamadas de
forma organizada e contínua.
{: .fs-3 }

No Linux, o event loop utiliza a primitiva epoll para monitorar milhares de
sockets simultaneamente:
  * Quando algo acontece (por exemplo, a chegada de dados pela rede), o epoll
notifica a thread do event loop.
  * Essa thread, então, trata o evento sem bloquear as demais conexões.

**Nota:** epoll é uma chamada de sistema do kernel Linux que implementa um mecanismo
de notificação de eventos de E/S altamente escalável.
{: .fs-3 }

## Mutiny

O Mutiny é a API reativa usada nos exemplos. Os métodos mais comuns são:
{: .fs-3 }

* **onItem:** reage a um resultado bem-sucedido de um `Uni` ou `Multi`.
* **call:** chama um método assíncrono e espera terminar.
* **invoke:** executa um efeito colateral e devolve o mesmo item.
* **transform:** transforma o item emitido em outro valor.
{: .fs-3 }

```java
repository.findById(user.id)
    .onItem().ifNotNull()
    .call(item -> {
        item.setName(user.getName());
        item.setEmail(user.getEmail());
        return repository.persistAndFlush(item);
  });
```
{: .fs-3 }

## Exemplo executável

O exemplo `exemplos/reactive` está no Quarkus 4.0.2.1, com `quarkus-rest`,
Hibernate Reactive Panache e o cliente MySQL reativo. O schema usa
`quarkus.hibernate-orm.schema-management.strategy=drop-and-create`.
{: .fs-3 }

```sh
git clone -b dev https://github.com/rodrigoprestesmachado/pw2
cd pw2/exemplos/reactive
./mvnw quarkus:dev
```
{: .fs-3 }

```java
@GET
@Produces(MediaType.TEXT_PLAIN)
public String hello() {
    return "Hello from Quarkus REST";
}
```
{: .fs-3 }

```java
@POST
@Path("/create")
@Consumes(MediaType.APPLICATION_FORM_URLENCODED)
@Produces(MediaType.APPLICATION_JSON)
public Uni<Response> createProduct(@FormParam("sku") String sku,
        @FormParam("name") String name,
        @FormParam("description") String description) {
    return controller.createProduct(sku, name, description)
            .onItem().ifNotNull().transform(product -> Response.ok(product).build());
}
```
{: .fs-3 }

O endpoint de produto devolve `Uni<Response>`: a thread do event loop não fica
parada enquanto o banco responde.
{: .fs-3 }

## Colocando tudo em prática 🎯

Estes exercícios usam `exemplos/reactive`. Faça um de cada vez.
{: .fs-3 }

### Exercício 1: subir o exemplo 🟢

**Objetivo:** executar o projeto reativo.
{: .fs-3 }

```sh
cd exemplos/reactive
./mvnw quarkus:dev
```

**Resultado esperado:** a aplicação sobe. O Docker precisa estar disponível para o MySQL de desenvolvimento.
{: .fs-3 }

### Exercício 2: chamar o hello 🟢

**Objetivo:** confirmar o endpoint REST.
{: .fs-3 }

```sh
curl -s http://localhost:8080/hello
```

**Resultado esperado:** `Hello from Quarkus REST`.
{: .fs-3 }

### Exercício 3: criar um produto 🟢

**Objetivo:** chamar o endpoint que devolve `Uni<Response>`.
{: .fs-3 }

```sh
curl -s -X POST http://localhost:8080/product/create \
  -d "sku=ABC" -d "name=Caderno" -d "description=Capa dura"
```

**Resultado esperado:** HTTP 200 e um JSON com o produto criado.
{: .fs-3 }

### Exercício 4: repetir a criação 🟢

**Objetivo:** observar a resposta reativa em uma segunda chamada.
{: .fs-3 }

Repita o `curl` do exercício 3 com outro `sku`.
{: .fs-3 }

**Resultado esperado:** HTTP 200 para o novo produto.
{: .fs-3 }

### Exercício 5: conferir o Quarkus 4 🟢

**Objetivo:** localizar no `pom.xml` e no `application.properties` as peças do exemplo.
{: .fs-3 }

**Resultado esperado:** o projeto usa `quarkus-rest`, `quarkus-hibernate-reactive-panache` e `quarkus.hibernate-orm.schema-management.strategy`.
{: .fs-3 }

## Teste seus conhecimentos 🧠

<center>
    <iframe src="https://pw2.rpmhub.dev/topicos/reactive/questions.html"
        title="Programação Reativa"
        width="90%" height="500"
        style="border:none;">
    </iframe>
</center>

## Referências 📚

* [Getting Started with Reactive](https://quarkus.io/guides/getting-started-reactive)
* [Mutiny](https://smallrye.io/smallrye-mutiny/)
{: .fs-3 }

<center>
<a href="https://rpmhub.dev" target="blanck"><img src="../../imgs/logo.png" alt="Rodrigo Prestes Machado" width="3%" height="3%" border=0 style="border:0; text-decoration:none; outline:none"></a><br/>
<a rel="license" href="http://creativecommons.org/licenses/by/4.0/">CC BY 4.0 DEED</a>
</center>
