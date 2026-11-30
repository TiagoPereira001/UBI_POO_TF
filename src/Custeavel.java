// FICHEIRO: Custeavel.java
// interface com custo e um metodo default para escrever em euros.

/**
 * Algo que tem um custo em euros.
 * <p>
 * {@link Reparacao} e {@link PedidoPeca} implementam esta interface.
 * O método {@link #custoEmEuros()} vem por omissão.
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
     * @return o custo em euros
     */
    double custo();

    /**
     * Devolve o custo numa frase com euros.
     *
     * @return o custo formatado, por exemplo {@code 12.50 eur}
     */
    default String custoEmEuros() {
        return String.format("%.2f eur", custo());
    }
}
