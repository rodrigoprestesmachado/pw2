---
layout: default
title: Instalação do Quarkus
nav_order: 2
---

# Instalação do Quarkus

Esta página mostra como preparar o ambiente e criar o primeiro projeto Quarkus 4.
{: .fs-3 }

<center>
    <iframe src="https://pw2.rpmhub.dev/topicos/quarkus-install/slides/index.html#/"
        title="Instalação do Quarkus"
        width="90%" height="500" style="border:none;">
    </iframe>
</center>

## Java 21 ou superior

O Quarkus 4 exige **Java 21 ou superior**. Nesta disciplina, a versão recomendada é o **Java 25**.
{: .fs-3 }

Confira a versão instalada:
{: .fs-3 }

```sh
java -version
javac -version
```
{: .fs-3 }

Se os dois comandos mostrarem a versão 21 ou mais recente, o requisito de Java está atendido. Se o Java ainda não estiver instalado, use o [SDKMAN](https://sdkman.io).
{: .fs-3 }

```sh
curl -s "https://get.sdkman.io" | bash
sdk install java 25-tem
```
{: .fs-3 }

No Windows, instale o SDKMAN pelo Git Bash ou pelo WSL, conforme a [documentação](https://sdkman.io/install).
{: .fs-3 }

## Criar o projeto no code.quarkus.io

A forma mais simples de começar é o [code.quarkus.io](https://code.quarkus.io). Escolha:
{: .fs-3 }

* ferramenta de build: Maven
* versão do Quarkus: 4.0.x
* Java: 21 ou 25
* extensão inicial: REST
{: .fs-3 }

<center>
    <img src="img/quarkusio.jpg" alt="Ilustração do site code.quarkus.io" width="400"/>
    <br>
    Fig 1 - Quarkus.io
</center>
{: .fs-3 }

Baixe o `.zip`, descompacte e, na pasta que contém o `pom.xml`, execute:
{: .fs-3 }

```sh
./mvnw quarkus:dev
```
{: .fs-3 }

A aplicação fica disponível em `http://localhost:8080`. O `mvnw` é o Maven Wrapper: ele executa o Maven sem exigir uma instalação prévia.
{: .fs-3 }

## Codespace

O [Codespace](https://github.com/features/codespaces) oferece um ambiente no navegador com VSCode. Crie um Codespace em branco, adicione `.devcontainer/devcontainer.json` e cole a [configuração](https://gist.github.com/rodrigoprestesmachado/84feb44d39bb944f4581cbb8c55e032d) do Quarkus.
{: .fs-3 }

<script src="https://gist.github.com/rodrigoprestesmachado/84feb44d39bb944f4581cbb8c55e032d.js"></script>
{: .fs-3 }

Depois, execute `Codespaces: Rebuild Container`. Em seguida, confirme a versão do Java:
{: .fs-3 }

```sh
java -version
```
{: .fs-3 }

O ambiente precisa mostrar Java 21 ou superior. Para subir a aplicação, use `quarkus dev` e abra a porta 8080 na aba Ports.
{: .fs-3 }

Use uma máquina com pelo menos 4 núcleos e 16 GB de RAM. O comando `Codespaces: Change machine type` altera esse tamanho.
{: .fs-3 }

## Projeto base

O repositório [rpmhubdev/pw2](https://github.com/rpmhubdev/pw2) é um template com o Codespace já configurado.
{: .fs-3 }

[![Open in Codespaces](https://github.com/codespaces/badge.svg)](https://github.com/codespaces/new?hide_repo_select=true&repo=rpmhubdev/pw2)

Depois de abrir o projeto, execute `quarkus dev` e acesse `http://localhost:8080`. Se o template ainda estiver em uma versão anterior do Quarkus, atualize o projeto com o CLI antes de seguir os demais tópicos.
{: .fs-3 }

## Quarkus no VSCode

A [extensão oficial do Quarkus](https://marketplace.visualstudio.com/items?itemName=redhat.vscode-quarkus) cria projetos, adiciona extensões e inicia o modo de desenvolvimento. No Codespace ela já vem instalada.
{: .fs-3 }

Para criar um projeto, abra a paleta de comandos e execute `Quarkus: Create a Quarkus Project`. Escolha Quarkus 4.0 e Java 21 ou 25.
{: .fs-3 }

## Quarkus CLI

Instale o CLI pelo SDKMAN:
{: .fs-3 }

```sh
sdk install quarkus
quarkus --version
```
{: .fs-3 }

Atualize o CLI antes de migrar um projeto antigo. Com o CLI atual, o comando abaixo aplica as receitas de migração para o Quarkus 4:
{: .fs-3 }

```sh
quarkus update --stream=4.0
```
{: .fs-3 }

`quarkus --help` lista os demais comandos, como criar, compilar e executar um projeto. No Codespace o CLI já vem instalado.
{: .fs-3 }

### Maven (opcional)

Os projetos desta disciplina usam o wrapper `mvnw`. Instalar o Maven continua útil para outros projetos Java:
{: .fs-3 }

```sh
sdk install maven
```
{: .fs-3 }

## Exercícios práticos

1. Execute `java -version` e `javac -version`. Anote a versão e confirme que ela é 21 ou superior.
2. Instale o Java 25 com o SDKMAN e torne essa versão a padrão da sessão.
3. Crie um projeto no [code.quarkus.io](https://code.quarkus.io) com Maven, Quarkus 4.0 e a extensão REST. Execute `./mvnw quarkus:dev` e abra `http://localhost:8080`.
4. Instale o Quarkus CLI e confira a versão com `quarkus --version`.
5. No projeto criado, execute `quarkus dev`, altere a mensagem do endpoint `/hello` e confirme a mudança no navegador sem reiniciar o processo manualmente.
{: .fs-3 }

## Teste seus conhecimentos

<center>
    <iframe src="https://pw2.rpmhub.dev/topicos/quarkus-install/questions.html"
        title="Instalação do Quarkus"
        width="90%" height="500"
        style="border:none;">
    </iframe>
</center>
{: .fs-3 }

## Referências

- Quarkus. [Quarkus 4.0 released](https://quarkus.io/blog/quarkus-4-0-released/).
- Quarkus. [Migration Guide 4.0](https://github.com/quarkusio/quarkus/wiki/Migration-Guide-4.0).
- Quarkus. [CLI tooling](https://quarkus.io/guides/cli-tooling).
{: .fs-3 }

<center>
    <a href="https://rpmhub.dev" target="blanck">
        <img src="../../imgs/logo.png" alt="Rodrigo Prestes Machado" width="3%" height="3%" border=0 style="border:0; text-decoration:none; outline:none">
    </a>
    <br>
    <a rel="license" href="http://creativecommons.org/licenses/by/4.0/">
        CC BY 4.0 DEED
    </a>
</center>
{: .fs-3 }
