// FICHEIRO: Cliente.java
// cliente herda de Pessoa. nif e morada. a verificacao do que se escreve esta no Main.

/**
 * Cliente da oficina Repara Santos.
 * <p>
 * Herda o nome e o telemóvel de {@link Pessoa}. Guarda o NIF e a morada.
 * O que se escreve no menu é verificado no {@link Main}, antes de criar o objeto.
 *
 * @author Tiago Bolota
 * @author Tiago Pereira
 * @version 2.0
 * @since 2026-11-23
 */
public class Cliente extends Pessoa {
    /** Marca da versão gravada. Mudou para 3 quando passou a herdar de Pessoa. */
    private static final long serialVersionUID = 3L;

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
        super(nome, telefone);
        this.nif = nif;
        this.morada = morada;
    }

    /**
     * Cria uma cópia de outro cliente.
     *
     * @param outro cliente a copiar
     */
    public Cliente(Cliente outro) {
        super(outro.getNome(), outro.getTelefone());
        this.nif = outro.nif;
        this.morada = outro.morada;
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
     * Devolve o tipo Cliente.
     *
     * @return {@code Cliente}
     */
    @Override
    public String getTipo() {
        return "Cliente";
    }

    /**
     * Devolve o cliente numa linha, com NIF e morada.
     *
     * @return o cliente numa linha, com NIF e morada
     */
    @Override
    public String toString() {
        return super.toString() + ", nif " + nif + ", " + morada;
    }
}
