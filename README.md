# ⚙️ Spring Boot Factory Pattern

Este repositório demonstra a implementação prática do padrão de projeto criacional **Factory Method** em uma aplicação **Java** utilizando o ecossistema **Spring Boot**. O objetivo principal é isolar a lógica de criação de objetos, mantendo o código flexível, extensível e com baixo acoplamento.

---

## 🛠️ Tecnologias Utilizadas

*   **Java 21**
*   **Spring Boot 3.x**
*   **Lombok** (Para redução de código boilerplate como getters, setters e construtores)

---

## 📐 O que é o Factory Method?

O **Factory Method** é um padrão de projeto que fornece uma interface para criar objetos em uma superclasse, mas permite que as subclasses alterem o tipo de objetos que serão criados. 

No contexto deste projeto, ele foi aplicado para encapsular as regras de instanciação de componentes do sistema, garantindo que novas implementações possam ser adicionadas no futuro sem a necessidade de modificar as classes que já consomem o serviço (respeitando o princípio Open/Closed do SOLID).

---

## 🗂️ Arquitetura do Exemplo

A estrutura foi desenhada seguindo as melhores práticas de Clean Code:

1.  **Product / Interface**: Define o contrato do objeto que a fábrica irá criar.
2.  **Concrete Products**: As implementações reais da interface que contêm comportamentos específicos.
3.  **Factory**: A classe responsável por receber os parâmetros necessários e decidir qual instância concreta construir e retornar.

---

## 🚀 Como Executar o Projeto

### Pré-requisitos
*   Java 21 instalado.
*   Sua IDE de preferência (IntelliJ IDEA, Eclipse, VS Code).

### Passos para execução
1. Clone o repositório:
   ```bash
   git clone [https://github.com/heliolevi/spring-boot-factory-pattern.git](https://github.com/heliolevi/spring-boot-factory-pattern.git)
   '''
Abra o projeto na sua IDE.

Deixe o Maven baixar as dependências do pom.xml automaticamente.

Execute o método main na classe principal da aplicação para ver o padrão Factory agindo na prática através dos logs do console.

💻 Como subir esse README para o GitHub agora?
Abra o terminal do seu IntelliJ dentro do projeto do Factory Pattern e execute os seguintes comandos para salvar e enviar as alterações:

'''PowerShell
git add README.md
git commit -m "docs: adicionar arquivo README explicativo do design pattern"
git push
'''
