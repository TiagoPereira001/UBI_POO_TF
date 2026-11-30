import static org.junit.Assert.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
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

        String texto = Main.textoPecasMaisMenosUsadas();
        assertTrue(texto.contains("Ecrã: 3"));
        assertTrue(texto.contains("Bateria: 1"));
    }

    /** Cliente com mais custo aparece no volume. */
    @Test
    public void testClientesMaiorVolume() {
        Main.clientes.add(new Cliente("Ana", 912345678L, "123456789", "Rua A"));
        Main.clientes.add(new Cliente("Bruno", 913456789L, "234567890", "Rua B"));
        Reparacao ra = new Reparacao("A", "Telemóvel", "Ana", dataHoje());
        Tecnico t = new Tecnico("Carlos", 914567890L, "telemóveis", 10.0);
        ra.atribuirTecnico(t);
        assertTrue(ra.adicionarHoras(5));
        Main.reparacoes.add(ra);
        Reparacao rb = new Reparacao("B", "Telemóvel", "Bruno", dataHoje());
        rb.atribuirTecnico(t);
        assertTrue(rb.adicionarHoras(1));
        Main.reparacoes.add(rb);

        String texto = Main.textoClientesMaiorVolume();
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

        String texto = Main.textoFaturacaoPeriodos();
        assertTrue(texto.contains("Hoje: 40,00 eur") || texto.contains("Hoje: 40.00 eur"));
        assertTrue(texto.contains("Total (todas as reparações): 40,00 eur")
            || texto.contains("Total (todas as reparações): 40.00 eur"));
    }

    /** Contagem por estado. */
    @Test
    public void testReparacoesPorEstado() {
        Reparacao r = new Reparacao("Avaria", "Telemóvel", "Ana", dataHoje());
        assertTrue(r.setEstado("em reparação"));
        Main.reparacoes.add(r);

        String texto = Main.textoReparacoesPorEstado();
        assertTrue(texto.contains("em reparação: 1"));
        assertTrue(texto.contains("recebida: 0"));
    }

    /** Data limite em dd-mm-aaaa. */
    private String dataHoje() {
        return LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
    }
}
