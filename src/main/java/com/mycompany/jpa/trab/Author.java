package com.mycompany.jpa.trab;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "authors")
public class Author {
    @Id
    @GeneratedValue()
    private int id;
    
    @Column(name = "name", nullable = false, length = 100)
    private String name;
    
    @Column(name = "email", length = 100)
    private String email;
    
    @OneToMany(mappedBy = "author", fetch = FetchType.EAGER)
    private List<Book> books;
    
    public Author() {};

    public Author(String name, String email) {
        this.name = name;
        this.email = email;
    }
    
    public Author(int id, String name, String email, List<Book> books) {
        this(name, email);
        this.id = id;
        this.books = books;
    }
    
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    
    public List<Book> getBooks() {
        return this.books;
    }
}
