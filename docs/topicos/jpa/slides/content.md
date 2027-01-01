<!-- .slide: data-background="#21093D" data-transition="convex" -->
# Hibernate e Panache 💾
<!-- .element: style="margin-bottom:80px; font-size: 50px; color:white; font-family: Marker Felt;" -->

Quarkus 4.0.2.1 · Java 21+
<!-- .element: style="margin-bottom:20px; font-size: 22px; color:white" -->



<!-- .slide: data-background="#21093D" data-transition="convex" -->
## O que muda no Quarkus 4
<!-- .element: style="margin-bottom:40px; font-size: 46px; color:white; font-family: Marker Felt;" -->

* Imports `jakarta.persistence`, `jakarta.transaction` e `jakarta.ws.rs`
<!-- .element: style="margin-bottom:28px; font-size: 24px; color:white" -->

* Schema: `quarkus.hibernate-orm.schema-management.strategy`
<!-- .element: style="margin-bottom:28px; font-size: 24px; color:white" -->

* Dados iniciais: `schema.sql` e `data.sql`
<!-- .element: style="margin-bottom:28px; font-size: 24px; color:white" -->

* MySQL mínimo: 8.4
<!-- .element: style="margin-bottom:28px; font-size: 24px; color:white" -->

* Panache clássico continua; Quarkus Data é uma opção nova
<!-- .element: style="margin-bottom:28px; font-size: 24px; color:white" -->



<!-- .slide: data-background="#21093D" data-transition="convex" -->
## Entidade com Panache
<!-- .element: style="margin-bottom:40px; font-size: 46px; color:white; font-family: Marker Felt;" -->

```java
@Entity
public class User extends PanacheEntity {
    private String name;
}
```
<!-- .element: style="margin-bottom:20px; font-size: 18px; font-family: arial; color:black; background-color: #F2FAF3;" -->

* `PanacheEntity` gera o `id`
<!-- .element: style="margin-bottom:20px; font-size: 24px; color:white" -->

* `persist()`, `listAll()` e `findById()`
<!-- .element: style="margin-bottom:20px; font-size: 24px; color:white" -->



<!-- .slide: data-background="#21093D" data-transition="convex" -->
## Relacionamentos
<!-- .element: style="margin-bottom:40px; font-size: 46px; color:white; font-family: Marker Felt;" -->

* `@OneToMany` com `@JoinColumn(name = "user_id")`
<!-- .element: style="margin-bottom:24px; font-size: 24px; color:white" -->

* `@ManyToMany` com tabela intermediária
<!-- .element: style="margin-bottom:24px; font-size: 24px; color:white" -->

* JSON bidirecional: `@JsonBackReference` e `@JsonManagedReference`
<!-- .element: style="margin-bottom:24px; font-size: 24px; color:white" -->



<!-- .slide: data-background="#21093D" data-transition="convex" -->
## REST e transação
<!-- .element: style="margin-bottom:40px; font-size: 46px; color:white; font-family: Marker Felt;" -->

* `@Path("/user")` e `@Transactional`
<!-- .element: style="margin-bottom:24px; font-size: 24px; color:white" -->

* `GET /user/save/{name}`, `/user/list` e `/user/list/{id}`
<!-- .element: style="margin-bottom:24px; font-size: 24px; color:white" -->

* Exemplo: `exemplos/hibernate`
<!-- .element: style="margin-bottom:24px; font-size: 24px; color:white" -->



<!-- .slide: data-background="#21093D" data-transition="convex" -->
## Exercícios de fixação 🎯
<!-- .element: style="margin-bottom:40px; font-size: 46px; color:white; font-family: Marker Felt;" -->

* 1. Subir `exemplos/hibernate`
<!-- .element: style="margin-bottom:18px; font-size: 23px; color:white" -->

* 2. Salvar um usuário
<!-- .element: style="margin-bottom:18px; font-size: 23px; color:white" -->

* 3. Listar usuários
<!-- .element: style="margin-bottom:18px; font-size: 23px; color:white" -->

* 4. Salvar uma mensagem
<!-- .element: style="margin-bottom:18px; font-size: 23px; color:white" -->

* 5. Conferir schema e MySQL 8.4
<!-- .element: style="margin-bottom:18px; font-size: 23px; color:white" -->

* Quiz teórico na página
<!-- .element: style="margin-bottom:18px; font-size: 23px; color:#FFD580" -->
