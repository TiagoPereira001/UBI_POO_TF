import static org.junit.Assert.*;
import modelo.*;
import org.junit.*;

/**
 * Testes unitários de {@link PedidoPeca}.
 *
 * @author Tiago Bolota
 * @author Tiago Pereira
 * @version 1.0
 */
public class PedidoPecaTest {
    private Peca peca;
    private PedidoPeca pedido;

    /** Cria uma peça com stock 2 e um pedido de 4 unidades a 12.5 eur. */
    @Before
    public void setUp() {
        peca = new Peca("Bateria", 12.5, 2);
        pedido = new PedidoPeca("Bateria", 4, "ElectroUBI", 12.5);
    }

    /** Testa o custo do pedido. */
    @Test
    public void testCustoDoPedido() {
        // 4 * 12.5 tem de dar 50.0
        assertEquals(50.0, pedido.custo(), 0.001);
    }

    /** Testa que receber soma a quantidade ao stock. */
    @Test
    public void testReceberAumentaStock() {
        // stock 2 + 4 recebidas tem de ficar 6
        assertTrue(pedido.receber(peca));
        assertEquals(6, peca.getQuantidade());
    }

    /** Testa que não dá para receber o mesmo pedido duas vezes. */
    @Test
    public void testReceberNaoDeixaReceberDuasVezes() {
        // segunda receção tem de falhar e o stock fica 6
        assertTrue(pedido.receber(peca));
        assertFalse(pedido.receber(peca));
        assertEquals(6, peca.getQuantidade());
    }
}
