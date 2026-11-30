import static org.junit.Assert.*;
import org.junit.*;

/**
 * Testes unitários de {@link Pessoa}, {@link Cliente} e {@link Tecnico}.
 *
 * @author Tiago Bolota
 * @author Tiago Pereira
 * @version 1.0
 */
public class PessoaTest {

    /** Verifica a ligação dinâmica de getTipo quando a referência Pessoa aponta para Cliente. */
    @Test
    public void testGetTipoDeClienteComReferenciaPessoa() {
        Pessoa p = new Cliente("Ana Silva", 912345678L, "123456789", "Rua da UBI 10");

        // mesmo com referência Pessoa, tem de chamar o getTipo de Cliente
        assertEquals("Cliente", p.getTipo());
        // o nome herdado da superclasse Pessoa tem de bater certo
        assertEquals("Ana Silva", p.getNome());
        // o telemóvel herdado da superclasse Pessoa tem de bater certo
        assertEquals(912345678L, p.getTelefone());
    }

    /** Verifica a ligação dinâmica de getTipo quando a referência Pessoa aponta para Tecnico. */
    @Test
    public void testGetTipoDeTecnicoComReferenciaPessoa() {
        Pessoa p = new Tecnico("Rui Costa", 934567890L, "Eletrónica", 15.0);

        // mesmo com referência Pessoa, tem de chamar o getTipo de Tecnico
        assertEquals("Técnico", p.getTipo());
        // o nome herdado da superclasse Pessoa tem de bater certo
        assertEquals("Rui Costa", p.getNome());
        // o telemóvel herdado da superclasse Pessoa tem de bater certo
        assertEquals(934567890L, p.getTelefone());
    }

    /** Verifica que o construtor de cópia de Cliente cria um objeto independente com os mesmos dados. */
    @Test
    public void testConstrutorCopiaClienteCriaObjetoDiferente() {
        Cliente original = new Cliente("Ana Silva", 912345678L, "123456789", "Rua da UBI 10");
        Cliente copia = new Cliente(original);

        // == tem de ser falso porque são dois objetos diferentes em memória
        assertFalse(original == copia);
        // o nome copiado tem de ser igual ao original
        assertEquals(original.getNome(), copia.getNome());
        // o telemóvel copiado tem de ser igual ao original
        assertEquals(original.getTelefone(), copia.getTelefone());
        // o NIF copiado tem de ser igual ao original
        assertEquals(original.getNif(), copia.getNif());
        // a morada copiada tem de ser igual à original
        assertEquals(original.getMorada(), copia.getMorada());
    }
}
