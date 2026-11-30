import java.io.Serializable;

// FICHEIRO: Pessoa.java

// POO: CLASSE ABSTRATA
/**
 * Pessoa da oficina, com nome e telemóvel.
 * {@link Cliente} e {@link Tecnico} estendem esta classe e definem {@link #getTipo()}.
 *
 * @author Tiago Bolota
 * @author Tiago Pereira
 * @version 1.0
 * @since 2026-11-30
 * @see Cliente
 * @see Tecnico
 */
public abstract class Pessoa implements Serializable {
    /** Versão da classe gravada em ficheiro. */
    private static final long serialVersionUID = 1L;

    /** Nome da pessoa. */
    private String nome;
    /** Telemóvel com 9 dígitos. */
    private long telefone;

    /**
     * Cria a pessoa.
     *
     * @param nome nome da pessoa
     * @param telefone telemóvel de 9 dígitos
     * @see Cliente
     * @see Tecnico
     */
    public Pessoa(String nome, long telefone) {
        this.nome = nome;
        this.telefone = telefone;
    }

    /**
     * Devolve o nome.
     *
     * @return nome
     */
    public String getNome() {
        return nome;
    }

    /**
     * Devolve o telemóvel.
     *
     * @return telemóvel
     */
    public long getTelefone() {
        return telefone;
    }

    // POO: METODO ABSTRATO
    /**
     * Devolve o tipo da pessoa (Cliente ou Técnico).
     *
     * @return tipo da pessoa
     */
    public abstract String getTipo();

    // POO: SOBREPOSICAO
    /**
     * Devolve a pessoa numa linha.
     *
     * @return texto com tipo, nome e telemóvel
     */
    @Override
    public String toString() {
        return getTipo() + ": " + nome + ", tel " + telefone;
    }
}
