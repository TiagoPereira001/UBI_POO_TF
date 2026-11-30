import static org.junit.Assert.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import org.junit.*;

/**
 * Testes unitários das validações partilhadas em {@link Main}.
 *
 * @author Tiago Bolota
 * @author Tiago Pereira
 * @version 1.0
 */
public class ValidacoesTest {

    /** Verifica a validação de NIF (exatamente 9 dígitos). */
    @Test
    public void testErroNifValidoEInvalido() {
        // 9 dígitos válidos devolvem null (sem erro)
        assertNull(Main.erroNif("123456789"));
        // menos de 9 dígitos tem de devolver frase de erro
        assertNotNull(Main.erroNif("12345"));
        // com letra no meio tem de devolver frase de erro
        assertNotNull(Main.erroNif("12345678a"));
    }

    /** Verifica a validação de telemóvel (9 dígitos sem zero à esquerda). */
    @Test
    public void testErroTelemovelValidoEInvalido() {
        // 9 dígitos sem começar por 0 devolvem null (sem erro)
        assertNull(Main.erroTelemovel("912345678"));
        // começar por 0 tem de devolver frase de erro
        assertNotNull(Main.erroTelemovel("012345678"));
        // menos de 9 dígitos tem de devolver frase de erro
        assertNotNull(Main.erroTelemovel("91234"));
    }

    /** Verifica que uma data futura em dd-mm-aaaa é aceite. */
    @Test
    public void testErroDataFuturaValida() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd-MM-uuuu");
        String amanha = LocalDate.now().plusDays(1).format(fmt);

        // data de amanhã no formato certo tem de devolver null (sem erro)
        assertNull(Main.erroData(amanha));
    }

    /** Verifica que uma data no passado é recusada. */
    @Test
    public void testErroDataPassadaRecusada() {
        // data anterior a hoje tem de devolver frase de erro
        assertNotNull(Main.erroData("01-01-2020"));
    }

    /** Verifica que datas fora do formato dd-mm-aaaa ou impossíveis são recusadas. */
    @Test
    public void testErroDataFormatoErradoRecusada() {
        // formato ano-mês-dia tem de ser recusado
        assertNotNull(Main.erroData("2026-12-06"));
        // 31 de fevereiro não existe e tem de ser recusado
        assertNotNull(Main.erroData("31-02-2026"));
        // texto qualquer tem de ser recusado
        assertNotNull(Main.erroData("texto"));
    }
}
