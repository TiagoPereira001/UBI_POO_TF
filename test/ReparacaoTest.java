import static org.junit.Assert.*;
import app.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import modelo.*;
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

    /** Testa autorizar só com horas e minutos. */
    @Test
    public void testAutorizarHorasEMinutos() {
        assertTrue(reparacao.definirOrcamento(10));
        // 0 dias, 2 horas e 30 minutos chega; a data prevista traz a hora
        assertTrue(reparacao.autorizar(0, 2, 30));
        String prevista = reparacao.getDataPrevista();
        assertTrue(prevista.matches("\\d{2}-\\d{2}-\\d{4} \\d{2}:\\d{2}"));
        String agora = LocalDateTime.now().plusHours(2).plusMinutes(30)
            .format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm"));
        String antes = LocalDateTime.now().plusHours(2).plusMinutes(29)
            .format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm"));
        assertTrue(prevista.equals(agora) || prevista.equals(antes));
    }

    /** Testa que um prazo todo a zero é recusado. */
    @Test
    public void testAutorizarPrazoZeroRecusa() {
        assertTrue(reparacao.definirOrcamento(10));
        // 0 dias, 0 horas e 0 minutos não é um prazo
        assertFalse(reparacao.autorizar(0, 0, 0));
        assertFalse(reparacao.isAutorizada());
    }

    /** Testa que um valor negativo no prazo é recusado. */
    @Test
    public void testAutorizarNegativoRecusa() {
        assertTrue(reparacao.definirOrcamento(10));
        // horas negativas não autorizam
        assertFalse(reparacao.autorizar(1, -1, 0));
        assertFalse(reparacao.isAutorizada());
    }

    /** Testa o detalhe do custo e o aviso quando passa o orçamento. */
    @Test
    public void testDetalheCustoComAviso() {
        Tecnico tecnico = new Tecnico("Rui Costa", 934567890L, "Telemóveis", 15.0);
        reparacao.definirOrcamento(1);
        reparacao.atribuirTecnico(tecnico);
        reparacao.usarPeca(peca);
        reparacao.adicionarHoras(2);
        String detalhe = reparacao.detalheCusto();
        // 25 de material + 2 h * 15 = 55.00, e passa o orçamento de 1.00
        assertTrue(detalhe.contains("Total: 55.00 eur"));
        assertTrue(detalhe.contains("Atenção: o custo já passa o orçamento de 1.00 eur."));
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
