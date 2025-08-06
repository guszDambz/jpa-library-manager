package com.mycompany.jpa.trab;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import jakarta.persistence.*;
import java.util.*;

public class AuthorDAOTest {

    @Mock
    private EntityManagerFactory emf;

    @Mock
    private EntityManager em;

    @Mock
    private EntityTransaction transaction;

    @Mock
    private TypedQuery<Author> query;
    

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
        when(emf.createEntityManager()).thenReturn(em);
        when(em.getTransaction()).thenReturn(transaction);
        when(em.createQuery(anyString(), eq(Author.class))).thenReturn(query);
        AuthorDAO.emf = emf; // Inicializando AuthorDAO com o mock do EntityManagerFactory
    }

    @Test
    @DisplayName("Testando o retorno da Lista")
    public void testList() {
        List<Author> expectedAuthors = Arrays.asList(new Author());
        when(query.getResultList()).thenReturn(expectedAuthors);

        List<Author> authors = AuthorDAO.list();

        assertNotNull(authors);
        assertEquals(1, authors.size());
    }
    
    @Test
    @DisplayName("Testar INSERIR com sucesso")
    public void testInsertSuccess() {
        Author author = new Author("A", "B");
        // Configura o mock do EntityManager para não fazer nada ao persistir o autor
        doNothing().when(em).persist(any(Author.class));
        // Configura o mock da transação para não fazer nada ao começar e ao fazer commit
        doNothing().when(transaction).begin();
        doNothing().when(transaction).commit();

        // Executa o método a ser testado
        assertDoesNotThrow(() -> AuthorDAO.insert(author));

        // Verifica se os métodos foram chamados conforme o esperado
        verify(em).persist(author);
        verify(transaction).begin();
        verify(transaction).commit();
        verify(em).close();
    }
    
    @Test
    @DisplayName("Testar o a exception do INSERIR")
    public void testInsertWithException() {
        Author author = new Author("A", "B");
        
        doNothing().when(transaction).begin();
        // Configura o mock do EntityManager para lançar uma exceção ao persistir
        doThrow(new RuntimeException("Não foi adcionado ao BD")).when(em).persist(any(Author.class));
        when(transaction.isActive()).thenReturn(true);
        doNothing().when(transaction).rollback();

        // Executa o método a ser testado e verifica se a exceção é lançada
        RuntimeException exception = assertThrows(RuntimeException.class, () -> AuthorDAO.insert(author));
        assertEquals("Não foi adcionado ao BD", exception.getMessage());

        // Verifica se os métodos foram chamados conforme o esperado
        verify(transaction).begin();
        verify(em).persist(author);
        verify(transaction).rollback();
        verify(em).close();
    }

    @Test
    @DisplayName("Testar BUSCA por id")
    public void testReadSuccess() {
        int authorId = 1;
        Author mockAuthor = new Author("A", "B");
        mockAuthor.setId(authorId);

        // Configura o mock do EntityManager para retornar o autor simulado
        when(em.find(Author.class, authorId)).thenReturn(mockAuthor);

        // Executa o método a ser testado
        Author result = AuthorDAO.read(authorId);

        // Verifica se o método retornou o autor correto
        assertEquals(mockAuthor, result);

        // Verifica se os métodos foram chamados conforme o esperado
        verify(em).find(Author.class, authorId);
        verify(em).close();
    }
    
    @Test
    @DisplayName("Testar a BUSCA NULL caso não tenha o id")
    public void testReadNotFound() {
        int authorId = 1;

        // Configura o mock do EntityManager para retornar null
        when(em.find(Author.class, authorId)).thenReturn(null);

        // Executa o método a ser testado
        Author result = AuthorDAO.read(authorId);

        // Verifica se o método retornou null
        assertNull(result);

        // Verifica se os métodos foram chamados conforme o esperado
        verify(em).find(Author.class, authorId);
        verify(em).close();
    }
    
    @Test
    @DisplayName("Testar o UPDATE com mudança de Nome e Email")
    public void testUpdateSuccess() {
        Author author = new Author("A", "B");
        author.setName("Test");
        author.setEmail("Email");
        
        // Configura o mock da transação para não fazer nada ao começar e ao fazer commit
        doNothing().when(transaction).begin();
        doNothing().when(transaction).commit();

        // Executa o método a ser testado
        assertDoesNotThrow(() -> AuthorDAO.update(author));
        assertEquals("Test", author.getName());
        assertEquals("Email", author.getEmail());

        // Verifica se os métodos foram chamados conforme o esperado
        verify(em).merge(author);
        verify(transaction).begin();
        verify(transaction).commit();
        verify(em).close();
    }
    
    @Test
    @DisplayName("Testar erro de exception do UPDATE")
    public void testUpdateWithException() {
        Author author = new Author("A", "B");
        author.setName("Name");
        
        doNothing().when(transaction).begin();
        // Configura o mock do EntityManager para lançar uma exceção ao fazer merge
        doThrow(new RuntimeException("Erro ao fazer o update")).when(em).merge(any(Author.class));
        when(transaction.isActive()).thenReturn(true);
        doNothing().when(transaction).rollback();

        // Executa o método a ser testado e verifica se a exceção é lançada
        RuntimeException exception = assertThrows(RuntimeException.class, () -> AuthorDAO.update(author));
        assertEquals("Erro ao fazer o update", exception.getMessage());

        // Verifica se os métodos foram chamados conforme o esperado
        verify(transaction).begin();
        verify(em).merge(author);
        verify(transaction).rollback();
        verify(em).close();
    }
    
    @Test
    @DisplayName("Testar o DELETE com sucesso")
    public void testDeleteSuccess() {
    	int id = 1;
        Author author = new Author("A", "B");
        when(em.find(Author.class, id)).thenReturn(author);
        // Configura o mock da transação para não fazer nada
        doNothing().when(em).remove(author);
        doNothing().when(transaction).begin();
        doNothing().when(transaction).commit();

        // Executa o método a ser testado
        assertDoesNotThrow(() -> AuthorDAO.delete(id));

        // Verifica se os métodos foram chamados conforme o esperado
        verify(em).find(Author.class, id);
        verify(em).remove(author);
        verify(transaction).begin();
        verify(transaction).commit();
        verify(em).close();
    }
    
    @Test
    @DisplayName("Testar DELETE com id incorreto")
    public void testDeleteAuthorNotFound() {
    	// Configura o mock da transação para não fazer nada
        int id = 1;
        when(em.find(Author.class, id)).thenReturn(null);
        doNothing().when(transaction).begin();
        doNothing().when(transaction).commit();

        // Executa o método a ser testado
        assertDoesNotThrow(() -> AuthorDAO.delete(id));

        // Verifica se os métodos foram chamados conforme o esperado
        verify(em).find(Author.class, id);
        verify(em, never()).remove(any(Author.class));
        verify(transaction).begin();
        verify(transaction).commit();
        verify(em).close();
    }
    
    

    @Test
    @DisplayName("Testar exception do DELETE")
    public void testDeleteWithException() {
        // Mock setup
        int id = 2;
        
     
        when(em.find(Author.class, id)).thenThrow(new RuntimeException("Error during find"));
        doNothing().when(transaction).begin();
        doNothing().when(transaction).rollback();
		when(transaction.isActive()).thenReturn(true);
        
        // Execute the method and expect exception
        assertThrows(RuntimeException.class, () -> AuthorDAO.delete(id));
     

        // Verify interactions
        verify(em).find(Author.class, id);
        verify(transaction).begin();
        verify(transaction, never()).commit();
        verify(transaction).rollback();
        verify(em).close();
    }
}
