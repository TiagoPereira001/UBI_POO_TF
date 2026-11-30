import static org.junit.Assert.*;
import org.junit.*;

/**
 * Testes unitários da classe {@link PedidoPeca}.
 *
 * @author Tiago Bolota
 * @author Tiago Pereira
 * @version 1.0
 */
public class PedidoPecaTest {

    /** Verifica o cálculo do custo de um pedido de peças. */
    @Test
    public void testCustoPedido() {
        PedidoPeca pedido = new PedidoPeca("Bateria", 4, "ElectroUBI", 12.5);
        assertEquals(50.0, pedido.custo(), 0.001);
    }

    /** Verifica que receber aumenta o stock da peça e não deixa receber duas vezes. */
    @Test
    public void testReceberPedido() {
        Peca peca = new Peca("Bateria", 12.5, 2);
        PedidoPeca pedido = new PedidoPeca("Bateria", 4, "ElectroUBI", 12.5);

        assertTrue(pedido.receber(peca));
        assertEquals(6, peca.getQuantidade());
        assertFalse(pedido.receber(peca));
        assertEquals(6, peca.getQuantidade());
    }
}
