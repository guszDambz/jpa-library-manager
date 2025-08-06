package com.mycompany.jpa.trab;

import java.util.List;
import java.util.Scanner;
import java.util.InputMismatchException;
import java.util.NoSuchElementException;

public class JpaTrab {
    static Scanner scanner = new Scanner(System.in);
    static int menuControl = 0;
    static int subMenuControl = 0;

    public static void main(String[] args) {
        AuthorDAO.init();
        BookDAO.init();

        do {
            System.out.println("---------- Menu ----------");
            System.out.println("0. Sair");
            System.out.println("1. Autores");
            System.out.println("2. Livros");
            menuControl = readInt();

            do {
                switch(menuControl) {
                    case 1 -> authorsMenu();
                    case 2 -> booksMenu();
                }
            } while(menuControl != 0 && subMenuControl != 0); 
        }  while (menuControl != 0);

        scanner.close();
    }

    public static void authorsMenu() {
        System.out.println("1 - Listar autores");
        System.out.println("2 - Inserir novo autor");
        System.out.println("3 - Atualizar autor");
        System.out.println("4 - Excluir autor");
        System.out.println("0 - Sair");

        subMenuControl = readInt();

        switch (subMenuControl) {
            case 1 -> {
                List<Author> authors = AuthorDAO.list();
                if (authors.isEmpty()) {
                    System.out.println("Não há autores cadastrados.");
                } else {
                    System.out.println("Lista de autores:\n");
                    for (Author author : authors) {
                        System.out.println("Id: " + author.getId());
                        System.out.println("Nome: " + author.getName());
                        System.out.println("Email: " + author.getEmail());
                        
                        List<Book> books = author.getBooks();
                        if(!books.isEmpty()) {
                            System.out.print("Livros: ");
                            
                            int count = 0;
                            for(Book book : books) {
                                System.out.print(book.getTitle());
                                count++;
                                
                                if(count != books.size()) {
                                    System.out.print(", ");
                                }
                            }
                        }
                        System.out.println("\n");
                    }
                }
            }
            case 2 -> {
                Author newAuthor = new Author();
                
                System.out.println("Digite o nome do autor:");
                newAuthor.setName(scanner.nextLine());
                
                System.out.println("Digite o email do autor:");
                newAuthor.setEmail(scanner.nextLine());
                
                AuthorDAO.insert(newAuthor);
                System.out.println("Autor inserido com sucesso.");
            }
            
            case 3 -> {
                Author updatedAuthor = new Author();
                
                System.out.println("Digite o ID do autor a ser atualizado:");
                updatedAuthor.setId(readInt());
                
                System.out.println("Digite o novo nome do autor:");
                updatedAuthor.setName(scanner.nextLine());
                
                System.out.println("Digite o novo email do autor:");
                updatedAuthor.setEmail(scanner.nextLine());
                
                AuthorDAO.update(updatedAuthor);
                System.out.println("Autor atualizado com sucesso.");
            }
                
            case 4 -> {
                System.out.println("Digite o ID do autor a ser excluído:");
                int id = readInt();
                
                AuthorDAO.delete(id);
                System.out.println("Autor excluído com sucesso.");
            }
            case 0 -> {
                System.out.println("Saindo...");
            }
            default -> System.out.println("Opção inválida. Tente novamente.");
        }
    }

    public static void booksMenu() {
        System.out.println("1 - Listar livros");
        System.out.println("2 - Inserir novo livro");
        System.out.println("3 - Atualizar livro");
        System.out.println("4 - Excluir livro");
        System.out.println("0 - Sair");

        subMenuControl = readInt();

        switch (subMenuControl) {
            case 1 -> {
                List<Book> books = BookDAO.list();
                if (books.isEmpty()) {
                    System.out.println("Não há livros cadastrados.");
                } else {
                    System.out.println("Lista de livros:\n");
                    for (Book book : books) {
                        System.out.println("Id: " + book.getId());
                        System.out.println("Titulo: " + book.getTitle());
                        System.out.println("Genero: " + book.getGenre());
                        System.out.println("Preço: " + book.getPrice());
                        
                        Author author = book.getAuthor();
                        if(author != null) {
                            System.out.println("Autor: " + author.getName());
                        }
                        
                        System.out.println("");
                    }
                }
            }
            case 2 -> {
                Book newBook = new Book();
                
                System.out.println("Digite o titulo do livro:");
                newBook.setTitle(scanner.nextLine());
                
                System.out.println("Digite o genero do livro:");
                newBook.setGenre(scanner.nextLine());
                
                System.out.println("Digite o valor do livro:");
                newBook.setPrice(readFloat());
                
                System.out.println("Digite id do autor do livro:");
                int authorId = readInt();
                
                Author author = AuthorDAO.read(authorId);
                if(author == null) {
                    System.out.println("Autor não existe");
                    break;
                }
                
                newBook.setAuthor(author);
                
                BookDAO.insert(newBook);
                System.out.println("Livro inserido com sucesso.");
            }
            
            case 3 -> {
                Book updatedBook = new Book();
                
                System.out.println("Digite o ID do livro a ser atualizado:");
                updatedBook.setId(readInt());
                
                System.out.println("Digite o novo titulo do livro:");
                updatedBook.setTitle(scanner.nextLine());
                
                System.out.println("Digite o novo genero do livro:");
                updatedBook.setGenre(scanner.nextLine());
                
                System.out.println("Digite o novo valor do livro:");
                updatedBook.setPrice(readFloat());
                
                System.out.println("Digite o novo id do autor do livro:");
                int authorId = readInt();
                
                Author author = AuthorDAO.read(authorId);
                if(author == null) {
                    System.out.println("Autor não existe");
                    break;
                }
                
                updatedBook.setAuthor(author);
                
                BookDAO.update(updatedBook);
                System.out.println("Livro atualizado com sucesso.");
            }
                
            case 4 -> {
                System.out.println("Digite o ID do livro a ser excluído:");
                int id = readInt();
                
                BookDAO.delete(id);
                System.out.println("Livro excluído com sucesso.");
            }
            case 0 -> {
                System.out.println("Saindo...");
            }
            default -> System.out.println("Opção inválida. Tente novamente.");
        }
    }

    private static int readInt() {
        while (true) {
            try {
                int result = scanner.nextInt();
                scanner.nextLine(); // Consome a quebra de linha pendente
                return result;
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Por favor, digite um número inteiro.");
                scanner.next(); // Limpar a entrada inválida
            }
        }
    }

    private static float readFloat() {
        while (true) {
            try {
                float result = scanner.nextFloat();
                scanner.nextLine(); // Consome a quebra de linha pendente
                return result;
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Por favor, digite um valor decimal.");
                scanner.next(); // Limpar a entrada inválida
            }
        }
    }
}
