<!-- .slide: data-background="#21093D" data-transition="convex" -->
# Programação Reativa
<!-- .element: style="margin-bottom:80px; font-size: 50px; color:white; font-family: Marker Felt;" -->

Quarkus 4.0.2.1 · Java 21+
<!-- .element: style="margin-bottom:20px; font-size: 22px; color:white" -->



<!-- .slide: data-background="#21093D" data-transition="convex" -->
## Por que reativo?
<!-- .element: style="margin-bottom:40px; font-size: 46px; color:white; font-family: Marker Felt;" -->

* O modelo bloqueante ocupa uma thread por requisição
<!-- .element: style="margin-bottom:24px; font-size: 24px; color:white" -->

* O event loop atende muitas conexões sem uma thread por cliente
<!-- .element: style="margin-bottom:24px; font-size: 24px; color:white" -->

* `Uni<T>`: um resultado futuro. `Multi<T>`: um fluxo
<!-- .element: style="margin-bottom:24px; font-size: 24px; color:white" -->



<!-- .slide: data-background="#21093D" data-transition="convex" -->
## Quarkus 4
<!-- .element: style="margin-bottom:40px; font-size: 46px; color:white; font-family: Marker Felt;" -->

* Vert.x 5: callbacks removidos na API direta
<!-- .element: style="margin-bottom:24px; font-size: 24px; color:white" -->

* Hibernate Reactive 5.1
<!-- .element: style="margin-bottom:24px; font-size: 24px; color:white" -->

* Exemplos usam Mutiny, `quarkus-rest` e schema `schema-management.strategy`
<!-- .element: style="margin-bottom:24px; font-size: 24px; color:white" -->



<!-- .slide: data-background="#21093D" data-transition="convex" -->
## Mutiny
<!-- .element: style="margin-bottom:40px; font-size: 46px; color:white; font-family: Marker Felt;" -->

* `onItem`: reage ao sucesso
<!-- .element: style="margin-bottom:20px; font-size: 24px; color:white" -->

* `call`: espera um método assíncrono
<!-- .element: style="margin-bottom:20px; font-size: 24px; color:white" -->

* `invoke`: efeito colateral, mesmo item
<!-- .element: style="margin-bottom:20px; font-size: 24px; color:white" -->

* `transform`: troca o valor emitido
<!-- .element: style="margin-bottom:20px; font-size: 24px; color:white" -->



<!-- .slide: data-background="#21093D" data-transition="convex" -->
## Exemplo
<!-- .element: style="margin-bottom:40px; font-size: 46px; color:white; font-family: Marker Felt;" -->

* `exemplos/reactive`
<!-- .element: style="margin-bottom:20px; font-size: 24px; color:white" -->

* `GET /hello` → `Hello from Quarkus REST`
<!-- .element: style="margin-bottom:20px; font-size: 24px; color:white" -->

* `POST /product/create` devolve `Uni<Response>`
<!-- .element: style="margin-bottom:20px; font-size: 24px; color:white" -->



<!-- .slide: data-background="#21093D" data-transition="convex" -->
## Exercícios de fixação 🎯
<!-- .element: style="margin-bottom:40px; font-size: 46px; color:white; font-family: Marker Felt;" -->

* 1. Subir `exemplos/reactive`
<!-- .element: style="margin-bottom:18px; font-size: 23px; color:white" -->

* 2. Chamar `/hello`
<!-- .element: style="margin-bottom:18px; font-size: 23px; color:white" -->

* 3. Criar um produto
<!-- .element: style="margin-bottom:18px; font-size: 23px; color:white" -->

* 4. Criar outro produto
<!-- .element: style="margin-bottom:18px; font-size: 23px; color:white" -->

* 5. Conferir extensões e schema do Quarkus 4
<!-- .element: style="margin-bottom:18px; font-size: 23px; color:white" -->

* Quiz teórico na página
<!-- .element: style="margin-bottom:18px; font-size: 23px; color:#FFD580" -->
