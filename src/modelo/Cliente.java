package modelo;

// herança: o Cliente é uma Pessoa
/**
 * Um cliente da oficina. O nome e o telemóvel vêm da {@link Pessoa},
 * aqui só juntamos o NIF e a morada.
 *
 * @author Tiago Bolota
 * @author Tiago Pereira
 * @version 2.0
 * @since 2026-11-23
 * @see Pessoa
 * @see Tecnico
 */
public class Cliente extends Pessoa {
    /** Versão da classe nos ficheiros .dat. */
    private static final long serialVersionUID = 3L;

    /** NIF com 9 dígitos. */
    private String nif;
    /** Morada do cliente. */
    private String morada;

    /**
     * Cria um cliente.
     *
     * @param nome nome do cliente
     * @param telefone telemóvel de 9 dígitos
     * @param nif NIF de 9 dígitos
     * @param morada morada não vazia
     * @see #Cliente(Cliente)
     * @see Pessoa
     */
    public Cliente(String nome, long telefone, String nif, String morada) {
        super(nome, telefone);
        this.nif = nif;
        this.morada = morada;
    }

    // sobrecarga: construtor de cópia, cria um cliente novo igual a outro
    /**
     * Cria uma cópia de outro cliente.
     *
     * @param outro cliente a copiar
     * @see #Cliente(String, long, String, String)
     * @see Pessoa
     */
    public Cliente(Cliente outro) {
        super(outro.getNome(), outro.getTelefone());
        this.nif = outro.nif;
        this.morada = outro.morada;
    }

    /**
     * Devolve o NIF.
     *
     * @return NIF
     */
    public String getNif() {
        return nif;
    }

    /**
     * Vê se o NIF é válido, com a regra oficial do dígito de controlo.
     *
     * @param texto o que foi escrito
     * @return a frase do erro, ou null se o NIF for válido
     */
    public static String erroNif(String texto) {
        if (!digitosCertos(texto, 9)) {
            return "O NIF tem de ter 9 dígitos.";
        }
        // regra oficial do NIF português: os 8 primeiros dígitos pesam de 9 até 2
        int soma = 0;
        for (int i = 0; i < 8; i++) {
            int digito = texto.charAt(i) - '0';
            soma = soma + digito * (9 - i);
        }
        int resto = soma % 11;
        int controlo = 11 - resto;
        if (controlo > 9) {
            controlo = 0;
        }
        int ultimo = texto.charAt(8) - '0';
        if (controlo != ultimo) {
            return "O NIF não é válido (dígito de controlo errado).";
        }
        return null;
    }

    /**
     * Devolve a morada.
     *
     * @return morada
     */
    public String getMorada() {
        return morada;
    }

    /**
     * Devolve o tipo Cliente.
     *
     * @return "Cliente"
     */
    @Override
    public String getTipo() {
        return "Cliente";
    }

    /**
     * Devolve o cliente numa linha.
     *
     * @return texto com dados do cliente
     */
    @Override
    public String toString() {
        return super.toString() + ", nif " + nif + ", " + morada;
    }
}
