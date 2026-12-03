package modelo;

import java.util.Locale;

// FICHEIRO: Custeavel.java

// POO: INTERFACE
/**
 * Interface para objetos com custo em euros ({@link Reparacao} e {@link PedidoPeca}).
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

    // POO: METODO DEFAULT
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
