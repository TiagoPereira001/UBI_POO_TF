import static org.junit.Assert.*;
import modelo.*;
import org.junit.*;

/**
 * Testes unitários de {@link Peca}.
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

    /** Testa baixar uma quantidade válida. */
    @Test
    public void testBaixarStockValido() {
        // stock 5, baixar 2 tem de deixar 3
        assertTrue(peca.baixar(2));
        assertEquals(3, peca.getQuantidade());
    }

    /** Testa que baixar não deixa o stock negativo nem aceita zero ou negativos. */
    @Test
    public void testBaixarNaoDeixaStockNegativo() {
        // stock 5, baixar 10 tem de falhar sem mexer no stock
        assertFalse(peca.baixar(10));
        assertEquals(5, peca.getQuantidade());
        assertFalse(peca.baixar(0));
        assertFalse(peca.baixar(-1));
    }

    /** Testa aumentar stock com quantidade válida. */
    @Test
    public void testAumentarStockValido() {
        // stock 5 + 4 tem de ficar 9
        assertTrue(peca.aumentar(4));
        assertEquals(9, peca.getQuantidade());
    }

    /** Testa que aumentar recusa zero e negativos. */
    @Test
    public void testAumentarRecusaZeroOuNegativo() {
        // 0 e negativos falham e o stock fica 5
        assertFalse(peca.aumentar(0));
        assertFalse(peca.aumentar(-3));
        assertEquals(5, peca.getQuantidade());
    }

    /** Testa mudar o preço para um valor positivo. */
    @Test
    public void testSetPrecoValido() {
        // preço positivo é aceite (delta 0.001 para double)
        assertTrue(peca.setPreco(12.5));
        assertEquals(12.5, peca.getPreco(), 0.001);
    }

    /** Testa que dois usos, de 1 e de 2, contam 3. */
    @Test
    public void testContarUsoSomaQuantidades() {
        Reparacao reparacao = new Reparacao("Ecrã partido", "Telemóvel", "Ana", "31-12-2026");
        // usar a peça duas vezes, quantidades 1 e 2, conta 3
        assertTrue(reparacao.usarPeca(peca));
        assertTrue(reparacao.usarPeca(peca, 2));
        assertEquals(3, peca.getVezesUsada());
    }

    /** Testa que setPreco recusa zero e negativos. */
    @Test
    public void testSetPrecoRecusaZeroOuNegativo() {
        // 0 e negativos falham e o preço fica 10.0
        assertFalse(peca.setPreco(0));
        assertFalse(peca.setPreco(-5.0));
        assertEquals(10.0, peca.getPreco(), 0.001);
    }
}
