import java.io.Serializable;

// FICHEIRO: Pessoa.java
// classe abstrata. cliente e tecnico herdam o nome e o telemovel.

/**
 * Pessoa da oficina, com nome e telemóvel.
 * <p>
 * É abstrata. {@link Cliente} e {@link Tecnico} dizem o tipo em
 * {@link #getTipo()}.
 *
 * @author Tiago Bolota
 * @author Tiago Pereira
 * @version 1.0
 * @since 2026-11-30
 */
public abstract class Pessoa implements Serializable {
    /** Marca da versão gravada. */
    private static final long serialVersionUID = 1L;

    /** Nome, só letras, espaços e hífen. */
    private String nome;
    /** Telemóvel com 9 dígitos, sem zero à esquerda. */
    private long telefone;

    /**
     * Cria a pessoa com o nome e o telemóvel já aceites.
     *
     * @param nome nome da pessoa
     * @param telefone telemóvel de 9 dígitos
     */
    public Pessoa(String nome, long telefone) {
        this.nome = nome;
        this.telefone = telefone;
    }

    /**
     * Devolve o nome.
     *
     * @return o nome
     */
    public String getNome() {
        return nome;
    }

    /**
     * Devolve o telemóvel.
     *
     * @return o telemóvel
     */
    public long getTelefone() {
        return telefone;
    }

    /**
     * Devolve o tipo da pessoa, por exemplo Cliente ou Técnico.
     *
     * @return o tipo da pessoa
     */
    public abstract String getTipo();

    /**
     * Devolve a pessoa numa linha, com o tipo e o telemóvel.
     *
     * @return a pessoa numa linha, com o tipo e o telemóvel
     */
    @Override
    public String toString() {
        return getTipo() + ": " + nome + ", tel " + telefone;
    }
}
