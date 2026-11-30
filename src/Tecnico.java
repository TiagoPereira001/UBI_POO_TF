// FICHEIRO: Tecnico.java
// tecnico de manutencao. especialidade e preco por hora.

/**
 * Técnico de manutenção da oficina.
 * <p>
 * Guarda a especialidade e o preço por hora. O nome e o telemóvel
 * vêm de {@link Pessoa}.
 *
 * @author Tiago Bolota
 * @author Tiago Pereira
 * @version 1.0
 * @since 2026-11-30
 */
public class Tecnico extends Pessoa {
    /** Marca da versão gravada. */
    private static final long serialVersionUID = 1L;

    /** Especialidade do técnico. */
    private String especialidade;
    /** Preço por hora em euros, maior que zero. */
    private double precoHora;

    /**
     * Cria o técnico com os dados já aceites.
     *
     * @param nome nome do técnico
     * @param telefone telemóvel de 9 dígitos
     * @param especialidade especialidade
     * @param precoHora preço por hora maior que zero
     */
    public Tecnico(String nome, long telefone, String especialidade, double precoHora) {
        super(nome, telefone);
        this.especialidade = especialidade;
        this.precoHora = precoHora;
    }

    /**
     * Devolve a especialidade.
     *
     * @return a especialidade
     */
    public String getEspecialidade() {
        return especialidade;
    }

    /**
     * Devolve o preço por hora.
     *
     * @return o preço por hora
     */
    public double getPrecoHora() {
        return precoHora;
    }

    /**
     * Devolve o tipo Técnico.
     *
     * @return {@code Técnico}
     */
    @Override
    public String getTipo() {
        return "Técnico";
    }

    /**
     * Devolve o técnico numa linha, com especialidade e preço por hora.
     *
     * @return o técnico numa linha, com especialidade e preço por hora
     */
    @Override
    public String toString() {
        return super.toString() + ", " + especialidade + ", " + precoHora + " eur/h";
    }
}
