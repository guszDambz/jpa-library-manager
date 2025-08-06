package com.mycompany.jpa.trab;

import jakarta.persistence.*;
import java.util.List;

public class AuthorDAO {
    static EntityManagerFactory emf; //estava como "private"
    
    public static void init() {
        emf = Persistence.createEntityManagerFactory("PSQL");
    }
    
    public static void insert(Author author) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        
        try {
            transaction.begin();
            em.persist(author);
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
    
    public static Author read(int id) {
        EntityManager em = emf.createEntityManager();
        Author author = em.find(Author.class, id);
        em.close();
        
        return author;
    }
    
    public static List<Author> list() {
        EntityManager em = emf.createEntityManager();
        List<Author> authors = em.createQuery("FROM Author", Author.class).getResultList();
        em.close();
        return authors;
    }
    
    public static void update(Author author) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        
         try {
            transaction.begin();
            em.merge(author);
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
            Author author = em.find(Author.class, id);
            if (author != null) {
                em.remove(author);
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
