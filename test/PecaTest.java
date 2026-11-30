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

    /** Cria uma peça nova antes de cada teste. */
    @Before
    public void setUp() {
        peca = new Peca("Resistência", 10.0, 5);
    }

    /** Verifica que baixar stock válido funciona e não deixa o stock negativo. */
    @Test
    public void testBaixarStock() {
        assertTrue(peca.baixar(2));
        assertEquals(3, peca.getQuantidade());
        assertFalse(peca.baixar(10));
        assertEquals(3, peca.getQuantidade());
        assertFalse(peca.baixar(0));
        assertFalse(peca.baixar(-1));
    }

    /** Verifica que aumentar recusa valores menores ou iguais a zero. */
    @Test
    public void testAumentarStock() {
        assertTrue(peca.aumentar(4));
        assertEquals(9, peca.getQuantidade());
        assertFalse(peca.aumentar(0));
        assertFalse(peca.aumentar(-3));
        assertEquals(9, peca.getQuantidade());
    }

    /** Verifica que setPreco recusa valores menores ou iguais a zero. */
    @Test
    public void testSetPreco() {
        assertTrue(peca.setPreco(12.5));
        assertEquals(12.5, peca.getPreco(), 0.001);
        assertFalse(peca.setPreco(0));
        assertFalse(peca.setPreco(-5.0));
        assertEquals(12.5, peca.getPreco(), 0.001);
    }
}
