package modelo;

import java.util.Locale;

// interface aqui
/**
 * Tudo o que tem um custo em euros: a {@link Reparacao} e o {@link PedidoPeca}.
 *
 * @author Tiago Bolota
 * @author Tiago Pereira
 * @version 1.0
 * @since 2026-11-30
 * @see Reparacao
 * @see PedidoPeca
 */
public interface Custeavel {
    /**
     * Devolve o custo em euros.
     *
     * @return custo em euros
     */
    double custo();

    // método default aqui
    /**
     * Devolve o custo formatado em euros.
     *
     * @return texto do custo, ex.: "12.50 eur"
     * @see #custo()
     */
    default String custoEmEuros() {
        return String.format(Locale.US, "%.2f eur", custo());
    }
}
