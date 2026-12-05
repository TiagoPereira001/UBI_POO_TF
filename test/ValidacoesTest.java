import static org.junit.Assert.*;
import app.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import modelo.*;
import org.junit.*;

/**
 * Testes unitários das validações de {@link Pessoa}, {@link Cliente} e {@link Teclado},
 * e das regras para apagar clientes e técnicos.
 *
 * @author Tiago Bolota
 * @author Tiago Pereira
 * @version 1.0
 */
public class ValidacoesTest {

    /** Testa o NIF: 9 dígitos e o dígito de controlo. */
    @Test
    public void testErroNifValidoEInvalido() {
        // 123456789 passa; o controlo errado e o texto curto falham
        assertNull(Cliente.erroNif("123456789"));
        assertEquals("O NIF não é válido (dígito de controlo errado).", Cliente.erroNif("123456788"));
        assertEquals("O NIF tem de ter 9 dígitos.", Cliente.erroNif("12345"));
        assertEquals("O NIF tem de ter 9 dígitos.", Cliente.erroNif("12345678a"));
    }

    /** Testa validação de telemóvel (9 dígitos sem zero inicial). */
    @Test
    public void testErroTelemovelValidoEInvalido() {
        // 9 dígitos válidos devolvem null; zero à esquerda ou curto devolve erro
        assertNull(Pessoa.erroTelemovel("912345678"));
        assertNotNull(Pessoa.erroTelemovel("012345678"));
        assertNotNull(Pessoa.erroTelemovel("91234"));
    }

    /** Testa que uma data futura em dd-mm-aaaa é aceite. */
    @Test
    public void testErroDataFuturaValida() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd-MM-uuuu");
        String amanha = LocalDate.now().plusDays(1).format(fmt);

        // data de amanhã é aceite (null)
        assertNull(Teclado.erroData(amanha));
    }

    /** Testa que uma data passada é recusada. */
    @Test
    public void testErroDataPassadaRecusada() {
        // data no passado devolve erro
        assertNotNull(Teclado.erroData("01-01-2020"));
    }

    /** Testa que datas mal formatadas ou impossíveis são recusadas. */
    @Test
    public void testErroDataFormatoErradoRecusada() {
        // ano-mês-dia, 31 de fevereiro e texto falham
        assertNotNull(Teclado.erroData("2026-12-06"));
        assertNotNull(Teclado.erroData("31-02-2026"));
        assertNotNull(Teclado.erroData("texto"));
    }

    /** Um cliente com reparações não se apaga; sem reparações já se apaga. */
    @Test
    public void testApagarClienteSoSemReparacoes() {
        Main.clientes.clear();
        Main.reparacoes.clear();
        Cliente ana = new Cliente("Ana Silva", 912345678L, "123456789", "Rua da UBI 10");
        Main.clientes.add(ana);
        Main.reparacoes.add(new Reparacao("Ecrã partido", "Ana Silva", "20-12-2030"));

        assertNotNull(Main.apagarCliente(ana));
        assertEquals(1, Main.clientes.size());

        Main.reparacoes.clear();
        assertNull(Main.apagarCliente(ana));
        assertEquals(0, Main.clientes.size());
    }

    /** Um técnico com reparações em curso não se apaga; depois de entregues já se apaga. */
    @Test
    public void testApagarTecnicoSoSemReparacoesEmCurso() {
        Main.tecnicos.clear();
        Main.reparacoes.clear();
        Tecnico rui = new Tecnico("Rui Costa", 934567890L, "Eletrónica", 15.0);
        Main.tecnicos.add(rui);
        Reparacao r = new Reparacao("Ecrã partido", "Ana Silva", "20-12-2030");
        r.atribuirTecnico(rui);
        Main.reparacoes.add(r);

        assertNotNull(Main.apagarTecnico(rui));
        assertEquals(1, Main.tecnicos.size());

        assertTrue(r.setEstado("entregue"));
        assertNull(Main.apagarTecnico(rui));
        assertEquals(0, Main.tecnicos.size());
    }
}
