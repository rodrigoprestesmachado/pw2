<!-- .slide: data-background-opacity="0.3" data-background-image="img/title.jpg" data-transition="convex" -->
# Instalação do Quarkus
<!-- .element: style="margin-bottom:100px; font-size: 60px; color:white; font-family: Marker Felt;" -->

Pressione 'F' para tela cheia
<!-- .element: style="margin-bottom:10px; font-size: 15px; color:white" -->

[versão em pdf](?print-pdf)
<!-- .element: style="margin-bottom 25px; font-size: 15px; color:white" -->



<!-- .slide: data-background="#21093D" data-transition="convex" -->
## Java 21 ou superior
<!-- .element: style="margin-bottom:40px; font-size: 48px; color:white; font-family: Marker Felt;" -->

* O Quarkus 4 exige Java 21 ou superior
<!-- .element: style="margin-bottom:35px; font-size: 26px; color:white" -->

* Java 25 é a versão recomendada nesta disciplina
<!-- .element: style="margin-bottom:35px; font-size: 26px; color:white" -->

* Confira com `java -version` e `javac -version`
<!-- .element: style="margin-bottom:35px; font-size: 26px; color:white" -->



<!-- .slide: data-background="#21093D" data-transition="convex" -->
## SDKMAN
<!-- .element: style="margin-bottom:40px; font-size: 48px; color:white; font-family: Marker Felt;" -->

* Instala e troca versões do Java, do Maven e do Quarkus CLI
<!-- .element: style="margin-bottom:35px; font-size: 26px; color:white" -->

* `sdk install java 25-tem`
<!-- .element: style="margin-bottom:35px; font-size: 26px; color:white" -->

* `sdk install quarkus`
<!-- .element: style="margin-bottom:35px; font-size: 26px; color:white" -->



<!-- .slide: data-background="#21093D" data-transition="convex" -->
## Como criar o projeto
<!-- .element: style="margin-bottom:40px; font-size: 48px; color:white; font-family: Marker Felt;" -->

* [code.quarkus.io](https://code.quarkus.io): escolha Maven, Java 21+ e Quarkus 4.0
<!-- .element: style="margin-bottom:35px; font-size: 26px; color:white" -->

* Quarkus CLI: `quarkus create app`
<!-- .element: style="margin-bottom:35px; font-size: 26px; color:white" -->

* Extensão do VSCode: `Quarkus: Create a Quarkus Project`
<!-- .element: style="margin-bottom:35px; font-size: 26px; color:white" -->



<!-- .slide: data-background="#21093D" data-transition="convex" -->
## Modo de desenvolvimento
<!-- .element: style="margin-bottom:40px; font-size: 48px; color:white; font-family: Marker Felt;" -->

* `./mvnw quarkus:dev` ou `quarkus dev`
<!-- .element: style="margin-bottom:35px; font-size: 26px; color:white" -->

* A aplicação sobe em `http://localhost:8080`
<!-- .element: style="margin-bottom:35px; font-size: 26px; color:white" -->

* O wrapper `mvnw` dispensa a instalação prévia do Maven
<!-- .element: style="margin-bottom:35px; font-size: 26px; color:white" -->



<!-- .slide: data-background="#21093D" data-transition="convex" -->
## Codespace e template
<!-- .element: style="margin-bottom:40px; font-size: 48px; color:white; font-family: Marker Felt;" -->

* O Codespace usa Java, Maven, Docker e o Quarkus CLI
<!-- .element: style="margin-bottom:35px; font-size: 26px; color:white" -->

* Confirme Java 21+ com `java -version` depois do rebuild
<!-- .element: style="margin-bottom:35px; font-size: 26px; color:white" -->

* O template `rpmhubdev/pw2` abre o ambiente já configurado
<!-- .element: style="margin-bottom:35px; font-size: 26px; color:white" -->



<!-- .slide: data-background="#21093D" data-transition="convex" -->
## Quarkus CLI
<!-- .element: style="margin-bottom:40px; font-size: 48px; color:white; font-family: Marker Felt;" -->

* Atualize o CLI antes de migrar um projeto
<!-- .element: style="margin-bottom:35px; font-size: 26px; color:white" -->

* `quarkus update --stream=4.0` atualiza um projeto para o Quarkus 4
<!-- .element: style="margin-bottom:35px; font-size: 26px; color:white" -->

* `quarkus --version` mostra a versão instalada
<!-- .element: style="margin-bottom:35px; font-size: 26px; color:white" -->
