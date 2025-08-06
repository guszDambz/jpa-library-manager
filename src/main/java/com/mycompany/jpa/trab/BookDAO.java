package com.mycompany.jpa.trab;

import jakarta.persistence.*;
import java.util.List;

public class BookDAO {
    static EntityManagerFactory emf; //estava como "private"
    
    public static void init() {
        emf = Persistence.createEntityManagerFactory("PSQL");
    }
    
    public static void insert(Book book) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        
        try {
            transaction.begin();
            em.persist(book);
            transaction.commit();
        } catch (Exception e) {
            if(transaction.isActive()) {
                transaction.rollback();
            }
            
            throw e;
        } finally {
            em.close();
        }
    }
    
    public static Book read(int id) {
        EntityManager em = emf.createEntityManager();
        Book book = em.find(Book.class, id);
        em.close();
        
        return book;
    }
    
    public static List<Book> list() {
        EntityManager em = emf.createEntityManager();
        List<Book> books = em.createQuery("FROM Book", Book.class).getResultList();
        em.close();
        return books;
    }
    
    public static void update(Book book) {
EntityManager em = emf.createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        
         try {
            transaction.begin();
            em.merge(book);
            transaction.commit();
        } catch (Exception e) {
            if(transaction.isActive()) {
                transaction.rollback();
            }
            
            throw e;
        } finally {
            em.close();
        }
    }
    
    public static void delete(int id) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        
         try {
            transaction.begin();
            Book book = em.find(Book.class, id);
            if (book != null) {
                em.remove(book);
            }
            transaction.commit();
        } catch (Exception e) {
            if(transaction.isActive()) {
                transaction.rollback();
            }
            
            throw e;
        } finally {
            em.close();
        }
    }
    
}
