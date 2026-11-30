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
    private Peca peca;
    private PedidoPeca pedido;

    /** Cria uma peça com stock 2 e um pedido de 4 unidades a 12.5 eur antes de cada teste. */
    @Before
    public void setUp() {
        peca = new Peca("Bateria", 12.5, 2);
        pedido = new PedidoPeca("Bateria", 4, "ElectroUBI", 12.5);
    }

    /** Verifica que custo devolve quantidade vezes preço unitário. */
    @Test
    public void testCustoDoPedido() {
        // 4 unidades * 12.5 eur tem de dar 50.0 eur
        assertEquals(50.0, pedido.custo(), 0.001);
    }

    /** Verifica que receber o pedido soma a quantidade ao stock da peça. */
    @Test
    public void testReceberAumentaStock() {
        // receber pela primeira vez tem de devolver true
        assertTrue(pedido.receber(peca));
        // stock inicial 2 + 4 recebidas tem de ficar 6
        assertEquals(6, peca.getQuantidade());
    }

    /** Verifica que o mesmo pedido não pode ser recebido duas vezes. */
    @Test
    public void testReceberNaoDeixaReceberDuasVezes() {
        // primeira receção funciona
        assertTrue(pedido.receber(peca));
        // segunda receção do mesmo pedido tem de ser recusada
        assertFalse(pedido.receber(peca));
        // o stock não pode voltar a subir (mantém-se 6)
        assertEquals(6, peca.getQuantidade());
    }
}
