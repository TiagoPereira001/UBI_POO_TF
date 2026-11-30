import static org.junit.Assert.*;
import org.junit.*;

/**
 * Testes unitários da classe {@link Reparacao}.
 *
 * @author Tiago Bolota
 * @author Tiago Pereira
 * @version 1.0
 */
public class ReparacaoTest {
    private Reparacao reparacao;
    private Peca peca;

    /** Cria uma reparação e uma peça antes de cada teste. */
    @Before
    public void setUp() {
        reparacao = new Reparacao("Ecrã partido", "Telemóvel", "Ana Silva", "20-12-2026");
        peca = new Peca("Ecrã LCD", 25.0, 5);
    }

    /** Verifica o estado inicial e a rejeição de estados inválidos. */
    @Test
    public void testEstadoInicialEValidacao() {
        assertEquals("recebida", reparacao.getEstado());
        assertTrue(reparacao.setEstado("em reparação"));
        assertEquals("em reparação", reparacao.getEstado());
        assertFalse(reparacao.setEstado("estado inventado"));
        assertEquals("em reparação", reparacao.getEstado());
    }

    /** Verifica que autorizar sem orçamento devolve false e funciona depois do orçamento. */
    @Test
    public void testAutorizarComESemOrcamento() {
        assertFalse(reparacao.autorizar(3));
        assertFalse(reparacao.definirOrcamento(0));
        assertFalse(reparacao.definirOrcamento(-10));
        assertTrue(reparacao.definirOrcamento(60.0));
        assertTrue(reparacao.autorizar(3));
    }

    /** Verifica usarPeca sobrecarregado, baixa de stock e cálculo de custo total. */
    @Test
    public void testUsarPecaECustoTotal() {
        Tecnico tecnico = new Tecnico("Rui Costa", 934567890L, "Telemóveis", 20.0);
        reparacao.atribuirTecnico(tecnico);

        assertTrue(reparacao.usarPeca(peca));
        assertEquals(4, peca.getQuantidade());
        assertTrue(reparacao.usarPeca(peca, 2));
        assertEquals(2, peca.getQuantidade());
        assertFalse(reparacao.usarPeca(peca, 10));
        assertEquals(2, peca.getQuantidade());

        assertFalse(reparacao.adicionarHoras(0));
        assertTrue(reparacao.adicionarHoras(2.5));

        // 3 peças * 25.0 = 75.0 + 2.5 horas * 20.0 = 50.0 -> total 125.0
        assertEquals(125.0, reparacao.custo(), 0.001);
    }
}
