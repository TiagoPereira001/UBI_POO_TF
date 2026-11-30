import static org.junit.Assert.*;
import org.junit.*;

/**
 * Testes unitários da classe {@link Peca}.
 *
 * @author Tiago Bolota
 * @author Tiago Pereira
 * @version 1.0
 */
public class PecaTest {
    private Peca peca;

    /** Cria uma peça com preço 10.0 e stock 5 antes de cada teste. */
    @Before
    public void setUp() {
        peca = new Peca("Resistência", 10.0, 5);
    }

    /** Verifica que baixar uma quantidade válida reduz o stock. */
    @Test
    public void testBaixarStockValido() {
        // baixar 2 de 5 tem de ser aceite
        assertTrue(peca.baixar(2));
        // o stock tem de ficar em 3
        assertEquals(3, peca.getQuantidade());
    }

    /** Verifica que baixar não deixa o stock negativo nem aceita zero ou negativos. */
    @Test
    public void testBaixarNaoDeixaStockNegativo() {
        // pedir 10 quando só há 5 tem de falhar
        assertFalse(peca.baixar(10));
        // o stock não pode mudar depois de uma tentativa recusada
        assertEquals(5, peca.getQuantidade());
        // quantidade zero tem de ser recusada
        assertFalse(peca.baixar(0));
        // quantidade negativa tem de ser recusada
        assertFalse(peca.baixar(-1));
    }

    /** Verifica que aumentar soma corretamente ao stock. */
    @Test
    public void testAumentarStockValido() {
        // aumentar 4 a 5 tem de ser aceite
        assertTrue(peca.aumentar(4));
        // o stock tem de passar para 9
        assertEquals(9, peca.getQuantidade());
    }

    /** Verifica que aumentar recusa zero e valores negativos. */
    @Test
    public void testAumentarRecusaZeroOuNegativo() {
        // aumentar 0 tem de ser recusado
        assertFalse(peca.aumentar(0));
        // aumentar -3 tem de ser recusado
        assertFalse(peca.aumentar(-3));
        // o stock tem de continuar igual a 5
        assertEquals(5, peca.getQuantidade());
    }

    /** Verifica que setPreco altera o preço quando o valor é positivo. */
    @Test
    public void testSetPrecoValido() {
        // preço positivo tem de ser aceite
        assertTrue(peca.setPreco(12.5));
        // o preço guardado tem de ser 12.5 (delta 0.001 para double)
        assertEquals(12.5, peca.getPreco(), 0.001);
    }

    /** Verifica que setPreco recusa zero e preços negativos. */
    @Test
    public void testSetPrecoRecusaZeroOuNegativo() {
        // preço 0 tem de ser recusado
        assertFalse(peca.setPreco(0));
        // preço negativo tem de ser recusado
        assertFalse(peca.setPreco(-5.0));
        // o preço original (10.0) não pode mudar
        assertEquals(10.0, peca.getPreco(), 0.001);
    }
}
