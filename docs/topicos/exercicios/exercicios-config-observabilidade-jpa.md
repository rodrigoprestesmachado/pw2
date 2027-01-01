---
layout: default
title: Exercícios (2 Avaliação)
parent: Segunda Avaliação
nav_order: 1
---

# Índice dos Exercícios (2 Avaliação) 📚

Esta página reúne, em um só lugar, os links para todos os exercícios práticos
e teóricos de JWT, Configuração, Health, Métricas, Fault Tolerance, Trace/Log
e Hibernate/Panache, conteúdos avaliados na Segunda Avaliação. Nenhum conteúdo
é duplicado aqui: cada link aponta diretamente para a seção correspondente na
página do tópico.
{: .fs-3 }

## JSON Web Token (JWT) 🔑

* [Exercício de Fixação Prático](../jwt/jwt.html#exercício-de-fixação-prático-%EF%B8%8F) — 3 exercícios simples (gerar, proteger e ler um token) seguidos do exercício principal (serviço "Users" com JWT sobre a arquitetura de empréstimo de livros).
* [Teste seus conhecimentos (quiz teórico)](../jwt/jwt.html#teste-seus-conhecimentos-) — estrutura do JWT, chaves pública/privada, `@RolesAllowed`, *sign* e *encrypt*.
{: .fs-3 }

## Configuração ⚙️

* [Exercícios de Fixação](../configuration/configuration.html#colocando-tudo-em-prática-dominando-a-configuração-) — `@ConfigProperty`, `Optional`/`defaultValue`, sobrescrita com `-D`, perfis `%dev`/`%prod` e arquivo `.env`.
* [Teste seus conhecimentos (quiz teórico)](../configuration/configuration.html#teste-seus-conhecimentos-) — Twelve-Factor, perfis, prioridades de configuração e propriedades de *build time* vs *runtime*.
{: .fs-3 }

## Health Checks ❤️

* [Exercício de Fixação Prático](../health/health.html#exercício-de-fixação-prático-%EF%B8%8F) — *liveness*, *readiness*, `withData`, Health UI e dependência de outro serviço via Rest Client.
* [Teste seus conhecimentos (quiz teórico)](../health/health.html#teste-seus-conhecimentos-) — endpoints `/q/health`, `/q/health/live`, `/q/health/ready` e anotações `@Liveness`/`@Readiness`.
{: .fs-3 }

## Métricas (Micrometer) 📊

* [Exercícios de Fixação](../metrics/metrics.html#colocando-tudo-em-prática-observabilidade-na-prática-) — `Counter`, `@Timed`, `Gauge`, *tags* dimensionais e métricas HTTP automáticas.
* [Teste seus conhecimentos (quiz teórico)](../metrics/metrics.html#teste-seus-conhecimentos-) — Micrometer, Prometheus, `/q/metrics`, `Counter` vs `Gauge` vs `Timer`.
{: .fs-3 }

## Fault Tolerance 🛡️

* [Exercícios de Fixação](../fault/fault.html#exercícios-de-fixação-) — `@Retry`, `@Fallback`, `@Timeout`, `@Bulkhead`, `@CircuitBreaker` e combinação das anotações.
* [Teste seus conhecimentos (quiz teórico)](../fault/fault.html#teste-seus-conhecimentos-) — comportamento das anotações de tolerância a falhas no Quarkus.
{: .fs-3 }

## Trace e Log 🔍

* [Exercícios de Fixação](../logging/logging.html#colocando-tudo-em-prática-exercícios-de-fixação-) — Jaeger na porta 4318, `traceId` no console, Graylog/GELF, fluxo *log* → `traceId` → *trace* e amostragem `1.0`.
* [Teste seus conhecimentos (quiz teórico)](../logging/logging.html#teste-seus-conhecimentos-) — diferença entre *trace* e *log*, OTLP HTTP, GELF, portas e correlação pelo `traceId`.
{: .fs-3 }

## Hibernate e Panache 💾

* [Projeto Quarkus e dependências](../jpa/hibernate.html#projeto-quarkus) — extensão `quarkus-hibernate-orm-panache` e JDBC.
* [Mapeamento objeto relacional](../jpa/hibernate.html#mapeamento-objeto-relacional) — `@Entity`, `PanacheEntity`, relacionamentos *one-to-many* e *many-to-many*.
* [RESTful Web Service](../jpa/hibernate.html#restful-web-service) — expor entidades Panache via recursos Jakarta REST.
* [Criteria](../jpa/hibernate.html#criteria) — consultas com a API Criteria.
* [Colocando tudo em prática](../jpa/hibernate.html#colocando-tudo-em-prática-) — cinco exercícios com `exemplos/hibernate`.
* [Teste seus conhecimentos (quiz teórico)](../jpa/hibernate.html#teste-seus-conhecimentos-) — `jakarta.*`, schema do Quarkus 4, Panache e MySQL 8.4.
* [Projeto prático (Codespaces / repositório)](../jpa/hibernate.html#como-implementar-) — exemplo completo de *chat* com Hibernate/Panache para praticar.
{: .fs-3 }

## Programação Reativa ⚡

* [Exemplo executável](../reactive/reactive.html#exemplo-executável) — `exemplos/reactive` no Quarkus 4.
* [Colocando tudo em prática](../reactive/reactive.html#colocando-tudo-em-prática-) — cinco exercícios com Mutiny e Hibernate Reactive.
* [Teste seus conhecimentos (quiz teórico)](../reactive/reactive.html#teste-seus-conhecimentos-) — `Uni`, `Multi`, Vert.x 5 e `quarkus-rest`.
{: .fs-3 }

## Simulado

* [Simulado: Segunda Avaliação](simulado2.html) — questões práticas e teóricas de revisão cobrindo todos os tópicos acima.
{: .fs-3 }

<center>
<a href="https://rpmhub.dev" target="blanck"><img src="../../imgs/logo.png" alt="Rodrigo Prestes Machado" width="3%" height="3%" border=0 style="border:0; text-decoration:none; outline:none"></a><br/>
<a rel="license" href="http://creativecommons.org/licenses/by/4.0/">CC BY 4.0 DEED</a>
</center>
