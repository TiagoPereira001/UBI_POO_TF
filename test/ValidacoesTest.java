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

    /** Verifica a validação de NIF (9 dígitos). */
    @Test
    public void testErroNif() {
        assertNull(Main.erroNif("123456789"));
        assertNotNull(Main.erroNif("12345"));
        assertNotNull(Main.erroNif("12345678a"));
        assertNotNull(Main.erroNif(""));
    }

    /** Verifica a validação de telemóvel (9 dígitos sem zero à esquerda). */
    @Test
    public void testErroTelemovel() {
        assertNull(Main.erroTelemovel("912345678"));
        assertNotNull(Main.erroTelemovel("012345678"));
        assertNotNull(Main.erroTelemovel("91234"));
        assertNotNull(Main.erroTelemovel("91234567a"));
    }

    /** Verifica a validação de data limite (formato dd-mm-aaaa e data não passada). */
    @Test
    public void testErroData() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd-MM-uuuu");
        String amanha = LocalDate.now().plusDays(1).format(fmt);

        assertNull(Main.erroData(amanha));
        assertNotNull(Main.erroData("01-01-2020"));
        assertNotNull(Main.erroData("2026-12-06"));
        assertNotNull(Main.erroData("31-02-2026"));
        assertNotNull(Main.erroData("texto"));
    }
}
