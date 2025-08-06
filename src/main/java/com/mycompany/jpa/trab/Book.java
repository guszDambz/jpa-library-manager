package com.mycompany.jpa.trab;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "books")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private int id;
    
    @Column(name = "title", nullable = false)
    private String title;
    
    @Column(name = "price", nullable = false)
    private float price;
    
    @Column(name = "genre", length = 100, nullable = false)
    private String genre;
    
    @ManyToOne
    @JoinColumn(name = "author_id", nullable = false)
    private Author author;
    
    public Book(String title, float price, String genre, int authorId) {
        this.title = title;
        this.price = price;
        this.genre = genre;
    }

    public Book(int id, String title, Date publishedAt, String publisher, float price, String genre, int pages, int authorId, Author author) {
        this(title, price, genre, authorId);
        this.id = id;
        this.author = author;
    }
    
    public Book() {};

    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public String getGenre() {
        return genre;
    }
    
    public void setGenre(String genre) {
        this.genre = genre;
    }

    public Author getAuthor() {
        return author;
    }
    
    public void setAuthor(Author author) {
        this.author = author;
    }
}
