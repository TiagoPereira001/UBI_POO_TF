import static org.junit.Assert.*;
import org.junit.*;

/**
 * Testes unitários de {@link Reparacao} e de {@link Main#reparacoesEmCurso(Tecnico)}.
 *
 * @author Tiago Bolota
 * @author Tiago Pereira
 * @version 1.0
 */
public class ReparacaoTest {
    private Reparacao reparacao;
    private Peca peca;

    /** Limpa as listas static do Main e cria uma reparação e uma peça antes de cada teste. */
    @Before
    public void setUp() {
        Main.tecnicos.clear();
        Main.reparacoes.clear();
        reparacao = new Reparacao("Ecrã partido", "Telemóvel", "Ana Silva", "20-12-2026");
        peca = new Peca("Ecrã LCD", 25.0, 5);
    }

    /** Verifica que uma reparação nova começa no estado recebida. */
    @Test
    public void testEstadoInicialRecebida() {
        // qualquer reparação criada tem de começar em "recebida"
        assertEquals("recebida", reparacao.getEstado());
    }

    /** Verifica que setEstado aceita estados da lista e recusa estados inventados. */
    @Test
    public void testSetEstadoAceitaValidoERecusaInvalido() {
        // "em reparação" existe em ESTADOS, logo tem de ser aceite
        assertTrue(reparacao.setEstado("em reparação"));
        // o estado atual tem de passar a "em reparação"
        assertEquals("em reparação", reparacao.getEstado());
        // um texto fora de ESTADOS tem de ser recusado
        assertFalse(reparacao.setEstado("estado inventado"));
        // depois de recusar, o estado anterior mantém-se
        assertEquals("em reparação", reparacao.getEstado());
    }

    /** Verifica que não dá para autorizar uma reparação sem orçamento. */
    @Test
    public void testAutorizarSemOrcamentoDevolveFalse() {
        // sem orçamento definido, autorizar tem de devolver false
        assertFalse(reparacao.autorizar(3));
    }

    /** Verifica que definir orçamento positivo deixa autorizar a reparação. */
    @Test
    public void testDefinirOrcamentoEAutorizar() {
        // orçamento 0 tem de ser recusado
        assertFalse(reparacao.definirOrcamento(0));
        // orçamento negativo tem de ser recusado
        assertFalse(reparacao.definirOrcamento(-10));
        // orçamento 60.0 tem de ser aceite
        assertTrue(reparacao.definirOrcamento(60.0));
        // já com orçamento, autorizar com 3 dias previstos tem de devolver true
        assertTrue(reparacao.autorizar(3));
    }

    /** Verifica as duas sobrecargas de usarPeca e a proteção de stock. */
    @Test
    public void testUsarPecaSobrecargaBaixaStock() {
        // usarPeca(peca) sem quantidade baixa 1 unidade (de 5 para 4)
        assertTrue(reparacao.usarPeca(peca));
        assertEquals(4, peca.getQuantidade());
        // usarPeca(peca, 2) baixa 2 unidades (de 4 para 2)
        assertTrue(reparacao.usarPeca(peca, 2));
        assertEquals(2, peca.getQuantidade());
        // pedir 10 unidades quando só há 2 tem de falhar sem mexer no stock
        assertFalse(reparacao.usarPeca(peca, 10));
        assertEquals(2, peca.getQuantidade());
    }

    /** Verifica o cálculo do custo total: material mais horas vezes preço por hora. */
    @Test
    public void testCustoTotalMaterialEMaoDeObra() {
        Tecnico tecnico = new Tecnico("Rui Costa", 934567890L, "Telemóveis", 20.0);
        reparacao.atribuirTecnico(tecnico);
        reparacao.usarPeca(peca);
        reparacao.usarPeca(peca, 2);

        // horas <= 0 têm de ser recusadas
        assertFalse(reparacao.adicionarHoras(0));
        // 2.5 horas têm de ser aceites
        assertTrue(reparacao.adicionarHoras(2.5));
        // 3 peças * 25.0 = 75.0 de material + 2.5 * 20.0 = 50.0 de mão de obra -> 125.0
        assertEquals(125.0, reparacao.custo(), 0.001);
    }

    /** Verifica que Main.reparacoesEmCurso conta só as reparações não entregues do técnico. */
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

        // as duas reparações ainda não foram entregues, logo tem 2 em curso
        assertEquals(2, Main.reparacoesEmCurso(t));

        r1.setEstado("entregue");
        // depois de entregar r1, só fica 1 reparação em curso
        assertEquals(1, Main.reparacoesEmCurso(t));
    }
}
