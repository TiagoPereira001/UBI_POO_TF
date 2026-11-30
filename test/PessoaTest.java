import static org.junit.Assert.*;
import org.junit.*;

/**
 * Testes unitários da hierarquia {@link Pessoa}, {@link Cliente} e {@link Tecnico}.
 *
 * @author Tiago Bolota
 * @author Tiago Pereira
 * @version 1.0
 */
public class PessoaTest {

    /** Verifica a ligação dinâmica de getTipo com referências do tipo Pessoa. */
    @Test
    public void testLigacaoDinamicaGetTipo() {
        Pessoa p1 = new Cliente("Ana Silva", 912345678L, "123456789", "Rua da UBI 10");
        Pessoa p2 = new Tecnico("Rui Costa", 934567890L, "Eletrónica", 15.0);

        assertEquals("Cliente", p1.getTipo());
        assertEquals("Técnico", p2.getTipo());
        assertEquals("Ana Silva", p1.getNome());
        assertEquals(912345678L, p1.getTelefone());
        assertEquals("Rui Costa", p2.getNome());
        assertEquals(934567890L, p2.getTelefone());
    }

    /** Verifica que o construtor de cópia de Cliente cria um objeto novo com os mesmos dados. */
    @Test
    public void testConstrutorCopiaCliente() {
        Cliente original = new Cliente("Ana Silva", 912345678L, "123456789", "Rua da UBI 10");
        Cliente copia = new Cliente(original);

        assertFalse(original == copia);
        assertEquals(original.getNome(), copia.getNome());
        assertEquals(original.getTelefone(), copia.getTelefone());
        assertEquals(original.getNif(), copia.getNif());
        assertEquals(original.getMorada(), copia.getMorada());
        assertEquals(original.toString(), copia.toString());
    }
}
