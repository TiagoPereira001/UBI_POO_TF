package modelo;

// FICHEIRO: Tecnico.java

// POO: HERANCA (extends Pessoa)
/**
 * Técnico de manutenção da oficina.
 * Herda nome e telemóvel de {@link Pessoa} e guarda especialidade e preço por hora.
 *
 * @author Tiago Bolota
 * @author Tiago Pereira
 * @version 1.0
 * @since 2026-11-30
 * @see Pessoa
 * @see Cliente
 */
public class Tecnico extends Pessoa {
    /** Versão da classe gravada em ficheiro. */
    private static final long serialVersionUID = 1L;

    /** Especialidade do técnico. */
    private String especialidade;
    /** Preço por hora em euros. */
    private double precoHora;

    /**
     * Cria um técnico.
     *
     * @param nome nome do técnico
     * @param telefone telemóvel de 9 dígitos
     * @param especialidade especialidade
     * @param precoHora preço por hora
     * @see Pessoa
     */
    public Tecnico(String nome, long telefone, String especialidade, double precoHora) {
        super(nome, telefone);
        this.especialidade = especialidade;
        this.precoHora = precoHora;
    }

    /**
     * Devolve a especialidade.
     *
     * @return especialidade
     */
    public String getEspecialidade() {
        return especialidade;
    }

    /**
     * Devolve o preço por hora.
     *
     * @return preço por hora
     */
    public double getPrecoHora() {
        return precoHora;
    }

    // POO: SOBREPOSICAO
    /**
     * Devolve o tipo Técnico.
     *
     * @return "Técnico"
     */
    @Override
    public String getTipo() {
        return "Técnico";
    }

    // POO: SOBREPOSICAO
    /**
     * Devolve o técnico numa linha.
     *
     * @return texto com dados do técnico
     */
    @Override
    public String toString() {
        return super.toString() + ", " + especialidade + ", " + precoHora + " eur/h";
    }
}
