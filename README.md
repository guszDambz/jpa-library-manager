# Projeto JPA com Hibernate e PostgreSQL

Este projeto foi desenvolvido como trabalho acadêmico na disciplina de Frameworks para Desenvolvimento. Ele demonstra o uso de JPA (Jakarta Persistence API) com Hibernate como provedor ORM, integrando um banco de dados PostgreSQL. O projeto está estruturado e gerenciado com Maven, incluindo testes automatizados com JUnit e Mockito.

## Tecnologias Utilizadas
- **Java 22**
- **Maven**
- **JPA (Jakarta Persistence API)**
- **Hibernate**
- **PostgreSQL**
- **JUnit Jupiter**
- **Mockito**

## Estrutura do Projeto
```
persistence.xml
pom.xml
src/
  main/
    java/
      com/mycompany/jpa/trab/
        Author.java
        AuthorDAO.java
        Book.java
        BookDAO.java
        JpaTrab.java
    resources/
      META-INF/
        persistence.xml
  test/
    java/
      com/mycompany/jpa/trab/
        AuthorDAOTest.java
        BookDAOTest.java
target/
  ...
```

## Testes
Os testes unitários estão localizados em `src/test/java/com/mycompany/jpa/trab/` e utilizam JUnit Jupiter e Mockito.

