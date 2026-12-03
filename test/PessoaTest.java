import static org.junit.Assert.*;
import modelo.*;
import org.junit.*;

/**
 * Testes unitários de {@link Pessoa}, {@link Cliente} e {@link Tecnico}.
 *
 * @author Tiago Bolota
 * @author Tiago Pereira
 * @version 1.0
 */
public class PessoaTest {

    /** Testa ligação dinâmica de getTipo com referência Pessoa para Cliente. */
    @Test
    public void testGetTipoDeClienteComReferenciaPessoa() {
        Pessoa p = new Cliente("Ana Silva", 912345678L, "123456789", "Rua da UBI 10");

        // ligação dinâmica chama getTipo de Cliente e herda nome e telemóvel
        assertEquals("Cliente", p.getTipo());
        assertEquals("Ana Silva", p.getNome());
        assertEquals(912345678L, p.getTelefone());
    }

    /** Testa ligação dinâmica de getTipo com referência Pessoa para Tecnico. */
    @Test
    public void testGetTipoDeTecnicoComReferenciaPessoa() {
        Pessoa p = new Tecnico("Rui Costa", 934567890L, "Eletrónica", 15.0);

        // ligação dinâmica chama getTipo de Tecnico e herda nome e telemóvel
        assertEquals("Técnico", p.getTipo());
        assertEquals("Rui Costa", p.getNome());
        assertEquals(934567890L, p.getTelefone());
    }

    /** Testa que o construtor de cópia cria um objeto novo com os mesmos dados. */
    @Test
    public void testConstrutorCopiaClienteCriaObjetoDiferente() {
        Cliente original = new Cliente("Ana Silva", 912345678L, "123456789", "Rua da UBI 10");
        Cliente copia = new Cliente(original);

        // referências diferentes (sem aliasing) mas mesmos atributos
        assertFalse(original == copia);
        assertEquals(original.getNome(), copia.getNome());
        assertEquals(original.getTelefone(), copia.getTelefone());
        assertEquals(original.getNif(), copia.getNif());
        assertEquals(original.getMorada(), copia.getMorada());
    }
}
