import static org.junit.Assert.*;
import app.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import modelo.*;
import org.junit.*;

/**
 * Testes das estatísticas do enunciado (§1) aplicadas ao tema 8.
 *
 * @author Tiago Bolota
 * @author Tiago Pereira
 * @version 1.0
 */
public class EstatisticasTest {

    /** Limpa as listas do Main antes de cada teste. */
    @Before
    public void setUp() {
        Main.clientes.clear();
        Main.pecas.clear();
        Main.reparacoes.clear();
        Main.tecnicos.clear();
        Main.pedidos.clear();
    }

    /** Peças usadas nas reparações aparecem nas estatísticas. */
    @Test
    public void testPecasMaisUsadas() {
        Peca ecran = new Peca("Ecrã", 20.0, 10);
        Peca bateria = new Peca("Bateria", 15.0, 10);
        Main.pecas.add(ecran);
        Main.pecas.add(bateria);
        Reparacao r = new Reparacao("Avaria", "Telemóvel", "Ana", dataHoje());
        assertTrue(r.usarPeca(ecran, 3));
        assertTrue(r.usarPeca(bateria, 1));
        Main.reparacoes.add(r);

        String texto = Estatisticas.textoPecasMaisMenosUsadas();
        assertTrue(texto.contains("Ecrã: 3"));
        assertTrue(texto.contains("Bateria: 1"));
    }

    /** Cliente com mais custo aparece no volume. */
    @Test
    public void testClientesMaiorVolume() {
        Main.clientes.add(new Cliente("Ana", 912345678L, "123456789", "Rua A"));
        Main.clientes.add(new Cliente("Bruno", 913456789L, "234567899", "Rua B"));
        Reparacao ra = new Reparacao("A", "Telemóvel", "Ana", dataHoje());
        Tecnico t = new Tecnico("Carlos", 914567890L, "telemóveis", 10.0);
        ra.atribuirTecnico(t);
        assertTrue(ra.adicionarHoras(5));
        Main.reparacoes.add(ra);
        Reparacao rb = new Reparacao("B", "Telemóvel", "Bruno", dataHoje());
        rb.atribuirTecnico(t);
        assertTrue(rb.adicionarHoras(1));
        Main.reparacoes.add(rb);

        String texto = Estatisticas.textoClientesMaiorVolume();
        int posAna = texto.indexOf("Ana");
        int posBruno = texto.indexOf("Bruno");
        assertTrue(posAna >= 0 && posBruno >= 0);
        assertTrue(posAna < posBruno);
    }

    /** Faturação do dia inclui o custo da reparação com data limite de hoje. */
    @Test
    public void testFaturacaoHoje() {
        Reparacao r = new Reparacao("Avaria", "Telemóvel", "Ana", dataHoje());
        Tecnico t = new Tecnico("Carlos", 914567890L, "telemóveis", 20.0);
        r.atribuirTecnico(t);
        assertTrue(r.adicionarHoras(2));
        Main.reparacoes.add(r);

        // o dia anterior à segunda não entra na semana; as datas são calculadas
        LocalDate hoje = LocalDate.now();
        LocalDate segunda = hoje.minusDays(hoje.getDayOfWeek().getValue() - 1);
        Reparacao fora = new Reparacao("Fora", "Telemóvel", "Ana", dataDe(segunda.minusDays(1)));
        fora.atribuirTecnico(t);
        assertTrue(fora.adicionarHoras(1));
        Main.reparacoes.add(fora);

        String texto = Estatisticas.textoFaturacaoPeriodos();
        assertTrue(texto.contains("Hoje: 40,00 eur") || texto.contains("Hoje: 40.00 eur"));
        assertTrue(texto.contains("Esta semana: 40,00 eur") || texto.contains("Esta semana: 40.00 eur"));
        assertTrue(texto.contains("Total (todas as reparações): 60,00 eur")
            || texto.contains("Total (todas as reparações): 60.00 eur"));
    }

    /** Contagem por estado. */
    @Test
    public void testReparacoesPorEstado() {
        Reparacao r = new Reparacao("Avaria", "Telemóvel", "Ana", dataHoje());
        assertTrue(r.setEstado("em reparação"));
        Main.reparacoes.add(r);

        String texto = Estatisticas.textoReparacoesPorEstado();
        assertTrue(texto.contains("em reparação: 1"));
        assertTrue(texto.contains("recebida: 0"));
    }

    /** Data limite em dd-mm-aaaa. */
    private String dataHoje() {
        return dataDe(LocalDate.now());
    }

    /**
     * Formata uma data em dd-mm-aaaa.
     *
     * @param data dia a escrever
     * @return a data no formato da oficina
     */
    private String dataDe(LocalDate data) {
        return data.format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
    }
}
