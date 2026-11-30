// FICHEIRO: Custeavel.java

/**
 * Interface para objetos com custo em euros ({@link Reparacao} e {@link PedidoPeca}).
 *
 * @author Tiago Bolota
 * @author Tiago Pereira
 * @version 1.0
 * @since 2026-11-30
 */
public interface Custeavel {
    /**
     * Devolve o custo em euros.
     *
     * @return custo em euros
     */
    double custo();

    /**
     * Devolve o custo formatado em euros.
     *
     * @return texto do custo, ex.: "12.50 eur"
     */
    default String custoEmEuros() {
        return String.format("%.2f eur", custo());
    }
}
