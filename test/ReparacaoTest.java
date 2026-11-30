import static org.junit.Assert.*;
import org.junit.*;

/**
 * Testes unitários de {@link Reparacao} e {@link Main#reparacoesEmCurso(Tecnico)}.
 *
 * @author Tiago Bolota
 * @author Tiago Pereira
 * @version 1.0
 */
public class ReparacaoTest {
    private Reparacao reparacao;
    private Peca peca;

    /** Limpa as listas do Main e cria uma reparação e uma peça antes de cada teste. */
    @Before
    public void setUp() {
        Main.tecnicos.clear();
        Main.reparacoes.clear();
        reparacao = new Reparacao("Ecrã partido", "Telemóvel", "Ana Silva", "20-12-2026");
        peca = new Peca("Ecrã LCD", 25.0, 5);
    }

    /** Testa o estado inicial de uma reparação nova. */
    @Test
    public void testEstadoInicialRecebida() {
        // qualquer reparação nova começa em "recebida"
        assertEquals("recebida", reparacao.getEstado());
    }

    /** Testa mudança para estado válido e recusa de estado inválido. */
    @Test
    public void testSetEstadoAceitaValidoERecusaInvalido() {
        // estado da lista é aceite; estado inventado falha sem alterar o anterior
        assertTrue(reparacao.setEstado("em reparação"));
        assertEquals("em reparação", reparacao.getEstado());
        assertFalse(reparacao.setEstado("estado inventado"));
        assertEquals("em reparação", reparacao.getEstado());
    }

    /** Testa que autorizar sem orçamento devolve false. */
    @Test
    public void testAutorizarSemOrcamentoDevolveFalse() {
        // sem orçamento definido não pode autorizar
        assertFalse(reparacao.autorizar(3));
    }

    /** Testa definir orçamento positivo e autorizar com dias previstos. */
    @Test
    public void testDefinirOrcamentoEAutorizar() {
        // orçamento <= 0 falha; orçamento 60.0 deixa autorizar
        assertFalse(reparacao.definirOrcamento(0));
        assertFalse(reparacao.definirOrcamento(-10));
        assertTrue(reparacao.definirOrcamento(60.0));
        assertTrue(reparacao.autorizar(3));
    }

    /** Testa as duas sobrecargas de usarPeca e a proteção de stock. */
    @Test
    public void testUsarPecaSobrecargaBaixaStock() {
        // usarPeca(p) tira 1, usarPeca(p, 2) tira 2, pedir 10 falha sem mexer nos 2 restantes
        assertTrue(reparacao.usarPeca(peca));
        assertEquals(4, peca.getQuantidade());
        assertTrue(reparacao.usarPeca(peca, 2));
        assertEquals(2, peca.getQuantidade());
        assertFalse(reparacao.usarPeca(peca, 10));
        assertEquals(2, peca.getQuantidade());
    }

    /** Testa o cálculo do custo total (material mais mão de obra). */
    @Test
    public void testCustoTotalMaterialEMaoDeObra() {
        Tecnico tecnico = new Tecnico("Rui Costa", 934567890L, "Telemóveis", 20.0);
        reparacao.atribuirTecnico(tecnico);
        reparacao.usarPeca(peca);
        reparacao.usarPeca(peca, 2);

        // 0 horas falha; 3 peças * 25.0 + 2.5h * 20.0 = 125.0
        assertFalse(reparacao.adicionarHoras(0));
        assertTrue(reparacao.adicionarHoras(2.5));
        assertEquals(125.0, reparacao.custo(), 0.001);
    }

    /** Testa a contagem de reparações em curso de um técnico. */
    @Test
    public void testReparacoesEmCursoDoTecnico() {
        Tecnico t = new Tecnico("Rui Costa", 934567890L, "Telemóveis", 20.0);
        Main.tecnicos.add(t);

        Reparacao r1 = new Reparacao("Ecrã partido", "Telemóvel", "Ana Silva", "20-12-2026");
        Reparacao r2 = new Reparacao("Bateria viciada", "Portátil", "João Vaz", "22-12-2026");
        r1.atribuirTecnico(t);
        r2.atribuirTecnico(t);
        Main.reparacoes.add(r1);
        Main.reparacoes.add(r2);

        // 2 atribuídas por entregar -> 2; depois de entregar r1 -> 1
        assertEquals(2, Main.reparacoesEmCurso(t));
        r1.setEstado("entregue");
        assertEquals(1, Main.reparacoesEmCurso(t));
    }
}
