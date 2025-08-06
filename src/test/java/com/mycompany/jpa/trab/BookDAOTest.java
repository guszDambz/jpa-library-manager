package com.mycompany.jpa.trab;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import jakarta.persistence.*;
import java.util.*;

public class BookDAOTest {
	
	@Mock
    private EntityManagerFactory emf;

    @Mock
    private EntityManager em;

    @Mock
    private EntityTransaction transaction;

    @Mock
    private TypedQuery<Book> query;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
        when(emf.createEntityManager()).thenReturn(em);
        when(em.getTransaction()).thenReturn(transaction);
        when(em.createQuery(anyString(), eq(Book.class))).thenReturn(query);
        BookDAO.emf = emf; // Inicializando BookDAO com o mock do EntityManagerFactory
    }
    
    @Test
    @DisplayName("Testando o retorno dos LIVROS")
    public void testList() {
        List<Book> expectedBooks = Arrays.asList(new Book());//adcionando 1 livro na lista
        when(query.getResultList()).thenReturn(expectedBooks);

        List<Book> books = BookDAO.list();

        assertNotNull(books);
        assertEquals(1, books.size());
    }
    
    @Test
    @DisplayName("Testar INSERIR com sucesso")
    public void testInsertSuccess() {
    	Book book = new Book();
        // Configura o mock do EntityManager para não fazer nada ao persistir o livro
        doNothing().when(em).persist(any(Book.class));
        // Configura o mock da transação para não fazer nada ao começar e ao fazer commit
        doNothing().when(transaction).begin();
        doNothing().when(transaction).commit();

        // Executa o método a ser testado
        assertDoesNotThrow(() -> BookDAO.insert(book));

        // Verifica se os métodos foram chamados conforme o esperado
        verify(em).persist(book);
        verify(transaction).begin();
        verify(transaction).commit();
        verify(em).close();
    }
    
    @Test
    @DisplayName("Testar o a exception do INSERIR")
    public void testInsertWithException() {
        Book book = new Book();
        
        doNothing().when(transaction).begin();
        // Configura o mock do EntityManager para lançar uma exceção ao persistir
        doThrow(new RuntimeException("Não foi adcionado ao BD")).when(em).persist(any(Book.class));
        when(transaction.isActive()).thenReturn(true);
        doNothing().when(transaction).rollback();

        // Executa o método a ser testado e verifica se a exceção é lançada
        RuntimeException exception = assertThrows(RuntimeException.class, () -> BookDAO.insert(book));
        assertEquals("Não foi adcionado ao BD", exception.getMessage());

        // Verifica se os métodos foram chamados conforme o esperado
        verify(transaction).begin();
        verify(em).persist(book);
        verify(transaction).rollback();
        verify(em).close();
    }
    
    @Test
    @DisplayName("Testar BUSCA por id")
    public void testReadSuccess() {
        int bookId = 2;
        Book mockBook = new Book();
        mockBook.setId(bookId);

        // Configura o mock do EntityManager para retornar o autor simulado
        when(em.find(Book.class, bookId)).thenReturn(mockBook);

        // Executa o método a ser testado
        Book result = BookDAO.read(2);

        // Verifica se o método retornou o autor correto
        assertEquals(mockBook, result);

        // Verifica se os métodos foram chamados conforme o esperado
        verify(em).find(Book.class, bookId);
        verify(em).close();
    }
    
    @Test
    @DisplayName("Testar a BUSCA NULL caso não tenha o id")
    public void testReadNotFound() {
        int bookId = 1;

        // Configura o mock do EntityManager para retornar null
        when(em.find(Book.class, bookId)).thenReturn(null);

        // Executa o método a ser testado
        Book result = BookDAO.read(bookId);

        // Verifica se o método retornou null
        assertNull(result);

        // Verifica se os métodos foram chamados conforme o esperado
        verify(em).find(Book.class, bookId);
        verify(em).close();
    }
    
    @Test
    @DisplayName("Testar o UPDATE com mudança de Titulo, Preço e Genero")
    public void testUpdateSuccess() {
        Book book = new Book();
        book.setTitle("Test");
        book.setPrice(12);
        book.setGenre("Genre");
        
        // Configura o mock da transação para não fazer nada ao começar e ao fazer commit
        doNothing().when(transaction).begin();
        doNothing().when(transaction).commit();

        // Executa o método a ser testado
        assertDoesNotThrow(() -> BookDAO.update(book));
        assertEquals("Test", book.getTitle());
        assertEquals(12, book.getPrice());
        assertEquals("Genre", book.getGenre());
       
        // Verifica se os métodos foram chamados conforme o esperado
        verify(em).merge(book);
        verify(transaction).begin();
        verify(transaction).commit();
        verify(em).close();
    }
    
    @Test
    @DisplayName("Testar erro de exception do UPDATE")
    public void testUpdateWithException() {
        Book book = new Book();
        book.setTitle("Titulo");
        
        doNothing().when(transaction).begin();
        // Configura o mock do EntityManager para lançar uma exceção ao fazer merge
        doThrow(new RuntimeException("Erro ao fazer o update")).when(em).merge(any(Book.class));
        when(transaction.isActive()).thenReturn(true);
        doNothing().when(transaction).rollback();

        // Executa o método a ser testado e verifica se a exceção é lançada
        RuntimeException exception = assertThrows(RuntimeException.class, () -> BookDAO.update(book));
        assertEquals("Erro ao fazer o update", exception.getMessage());

        // Verifica se os métodos foram chamados conforme o esperado
        verify(transaction).begin();
        verify(em).merge(book);
        verify(transaction).rollback();
        verify(em).close();
    }
    
    @Test
    @DisplayName("Testar o DELETE com sucesso")
    public void testDeleteSuccess() {
    	int id = 1;
        Book book = new Book();
        when(em.find(Book.class, id)).thenReturn(book);
        // Configura o mock da transação para não fazer nada
        doNothing().when(em).remove(book);
        doNothing().when(transaction).begin();
        doNothing().when(transaction).commit();

        // Executa o método a ser testado
        assertDoesNotThrow(() -> BookDAO.delete(id));

        // Verifica se os métodos foram chamados conforme o esperado
        verify(em).find(Book.class, id);
        verify(em).remove(book);
        verify(transaction).begin();
        verify(transaction).commit();
        verify(em).close();
    }
    
    @Test
    @DisplayName("Testar DELETE com id incorreto")
    public void testDeleteBookrNotFound() {
    	// Configura o mock da transação para não fazer nada
        int id = 1;
        when(em.find(Book.class, id)).thenReturn(null);
        doNothing().when(transaction).begin();
        doNothing().when(transaction).commit();

        // Executa o método a ser testado
        assertDoesNotThrow(() -> BookDAO.delete(id));

        // Verifica se os métodos foram chamados conforme o esperado
        verify(em).find(Book.class, id);
        verify(em, never()).remove(any(Book.class));
        verify(transaction).begin();
        verify(transaction).commit();
        verify(em).close();
    }
    
}
