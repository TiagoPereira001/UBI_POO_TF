import java.io.Serializable;

// FICHEIRO: Cliente.java
// nome, telemovel, nif e morada. a verificacao do que se escreve esta no Main.

/**
 * Cliente da oficina Repara Santos.
 * <p>
 * Guarda o nome, o telemóvel, o NIF e a morada. O que se escreve no menu
 * é verificado no {@link Main}, antes de criar o objeto.
 *
 * @author Tiago Bolota
 * @author Tiago Pereira
 * @version 1.0
 * @since 2026-11-23
 */
public class Cliente implements Serializable {
    /** Marca da versão gravada. Mudou para 2 quando o telemóvel passou a número. */
    private static final long serialVersionUID = 2L;

    /** Nome, só letras, espaços e hífen. */
    private String nome;
    /** Telemóvel com 9 dígitos, sem zero à esquerda. */
    private long telefone;
    /** NIF com 9 dígitos, guardado como texto. */
    private String nif;
    /** Morada, não vazia. */
    private String morada;

    /**
     * Cria o cliente com os quatro dados já aceites.
     *
     * @param nome nome do cliente
     * @param telefone telemóvel de 9 dígitos
     * @param nif NIF de 9 dígitos
     * @param morada morada não vazia
     */
    public Cliente(String nome, long telefone, String nif, String morada) {
        this.nome = nome;
        this.telefone = telefone;
        this.nif = nif;
        this.morada = morada;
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
     * Devolve o NIF.
     *
     * @return o NIF
     */
    public String getNif() {
        return nif;
    }

    /**
     * Devolve a morada.
     *
     * @return a morada
     */
    public String getMorada() {
        return morada;
    }

    /**
     * Devolve o cliente numa linha, para o menu e para a janela.
     *
     * @return o cliente numa linha, para o menu e para a janela
     */
    @Override
    public String toString() {
        return nome + ", tel " + telefone + ", nif " + nif + ", " + morada;
    }
}
