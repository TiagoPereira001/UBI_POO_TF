import static org.junit.Assert.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import org.junit.*;

/**
 * Testes unitários das validações de {@link Pessoa}, {@link Cliente} e {@link Main}.
 *
 * @author Tiago Bolota
 * @author Tiago Pereira
 * @version 1.0
 */
public class ValidacoesTest {

    /** Testa validação de NIF (9 dígitos). */
    @Test
    public void testErroNifValidoEInvalido() {
        // 9 dígitos devolvem null; curto ou com letra devolve mensagem de erro
        assertNull(Cliente.erroNif("123456789"));
        assertNotNull(Cliente.erroNif("12345"));
        assertNotNull(Cliente.erroNif("12345678a"));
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
        assertNull(Main.erroData(amanha));
    }

    /** Testa que uma data passada é recusada. */
    @Test
    public void testErroDataPassadaRecusada() {
        // data no passado devolve erro
        assertNotNull(Main.erroData("01-01-2020"));
    }

    /** Testa que datas mal formatadas ou impossíveis são recusadas. */
    @Test
    public void testErroDataFormatoErradoRecusada() {
        // ano-mês-dia, 31 de fevereiro e texto falham
        assertNotNull(Main.erroData("2026-12-06"));
        assertNotNull(Main.erroData("31-02-2026"));
        assertNotNull(Main.erroData("texto"));
    }
}
