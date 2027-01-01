<!-- .slide: data-background-opacity="0.3" data-background-image="https://pw2.rpmhub.dev/topicos/microservices/slides/img/title.jpg" data-transition="convex" -->
# Micro Serviços
<!-- .element: style="margin-bottom:100px; font-size: 60px; color:white; font-family: Marker Felt;" -->

Pressione 'F' para tela cheia
<!-- .element: style="margin-bottom:10px; font-size: 15px; color:white" -->

[versão em pdf](?print-pdf)
<!-- .element: style="margin-bottom 25px; font-size: 15px; color:white" -->


<!-- .slide: data-background="#21093D" data-transition="convex" -->
## O que são Microserviços?
<!-- .element: style="margin-bottom:90px; font-size: 50px; color:white; font-family: Marker Felt;" -->

* Micro serviços são uma abordagem de arquitetura de software que consiste em
dividir uma aplicação em um conjunto de serviços independentes, cada um
executando um processo de negócio específico.
<!-- .element: style="margin-bottom:30px; font-size: 25px; color:white" -->


<!-- .slide: data-background="#21093D" data-transition="convex" -->
## Vantagens dos Microserviços
<!-- .element: style="margin-bottom:50px; font-size: 50px; color:white; font-family: Marker Felt;" -->

1. Escalabilidade Independente
<!-- .element: style="margin-bottom:30px; font-size: 25px; color:white" -->
2. Desenvolvimento Independente
<!-- .element: style="margin-bottom:30px; font-size: 25px; color:white" -->
3. Resiliência
<!-- .element: style="margin-bottom:30px; font-size: 25px; color:white" -->
5. Tecnologia Adequada
<!-- .element: style="margin-bottom:30px; font-size: 25px; color:white" -->
6. Facilidade de Manutenção
<!-- .element: style="margin-bottom:30px; font-size: 25px; color:white" -->


<!-- .slide: data-background="#21093D" data-transition="convex" -->
## Desvantagens dos Microserviços
<!-- .element: style="margin-bottom:50px; font-size: 50px; color:white; font-family: Marker Felt;" -->

1. Complexidade Operacional
<!-- .element: style="margin-bottom:30px; font-size: 25px; color:white" -->
2. Overhead de Comunicação
<!-- .element: style="margin-bottom:30px; font-size: 25px; color:white" -->
3. Consistência de Dados
<!-- .element: style="margin-bottom:30px; font-size: 25px; color:white" -->
4. Testabilidade
<!-- .element: style="margin-bottom:30px; font-size: 25px; color:white" -->
5. Custo de Infraestrutura
<!-- .element: style="margin-bottom:30px; font-size: 25px; color:white" -->


<!-- .slide: data-background="#21093D" data-transition="convex" -->
## Coreografia e orquestração
<!-- .element: style="margin-bottom:50px; font-size: 50px; color:white; font-family: Marker Felt;" -->

* Coreografia: cada serviço coordena as próprias ações
<!-- .element: style="margin-bottom:30px; font-size: 25px; color:white" -->

* Orquestração: um serviço central coordena os demais
<!-- .element: style="margin-bottom:30px; font-size: 25px; color:white" -->



<!-- .slide: data-background="#21093D" data-transition="convex" -->
## Eclipse MicroProfile e Quarkus 4
<!-- .element: style="margin-bottom:50px; font-size: 50px; color:white; font-family: Marker Felt;" -->

* MicroProfile reúne especificações Java para micro serviços
<!-- .element: style="margin-bottom:30px; font-size: 25px; color:white" -->

* Os exemplos usam Quarkus 4.0.2.1 e Java 21 ou superior
<!-- .element: style="margin-bottom:30px; font-size: 25px; color:white" -->

* `library/catalog` e `library/loans` são dois serviços independentes
<!-- .element: style="margin-bottom:30px; font-size: 25px; color:white" -->



<!-- .slide: data-background="#21093D" data-transition="convex" -->
## Referências
<!-- .element: style="margin-bottom:50px; font-size: 50px; color:white; font-family: Marker Felt;" -->

* Alex Soto Bueno; Jason Porter; [Quarkus Cookbook: Kubernetes-Optimized Java Solutions.](https://www.amazon.com.br/gp/product/B08D364VMD/ref=as_li_tl?ie=UTF8&camp=1789&creative=9325&creativeASIN=B08D364VMD&linkCode=as2&tag=rpmhub-20&linkId=2f82a4bb959a1797ec9791e0af68d1af) Editora: O'Reilly Media, 2020.
<!-- .element: style="margin-bottom:50px; font-size: 25px; color:white" -->

* SMALLRYE FAULT TOLERANCE disponível em: [https://quarkus.io/guides/smallrye-fault-tolerance](https://quarkus.io/guides/smallrye-fault-tolerance)
<!-- .element: style="margin-bottom:70px; font-size: 25px; color:white" -->

<center>
<a href="https://rpmhub.dev" target="blanck"><img src="../../../imgs/logo.png" alt="Rodrigo Prestes Machado" width="3%" height="3%" border=0 style="border:0; text-decoration:none; outline:none"></a><br/>
<a rel="license" href="http://creativecommons.org/licenses/by/4.0/">CC BY 4.0 DEED</a>
</center>