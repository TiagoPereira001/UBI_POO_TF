package persistencia;

import app.Main;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

// FICHEIRO: Ficheiros.java
// GRAVAR: dados/clientes.dat, dados/pecas.dat, dados/reparacoes.dat,
//         dados/tecnicos.dat, dados/pedidos.dat

/**
 * Grava e lê as cinco listas do {@link app.Main}.
 * Cada lista fica no seu ficheiro em dados/.
 *
 * @author Tiago Bolota
 * @author Tiago Pereira
 * @version 1.0
 * @since 2026-12-03
 * @see app.Main
 */
public class Ficheiros {
    /** Caminho do ficheiro dos clientes. */
    private static final String FICHEIRO_CLIENTES = "dados/clientes.dat";
    /** Caminho do ficheiro das peças. */
    private static final String FICHEIRO_PECAS = "dados/pecas.dat";
    /** Caminho do ficheiro das reparações. */
    private static final String FICHEIRO_REPARACOES = "dados/reparacoes.dat";
    /** Caminho do ficheiro dos técnicos. */
    private static final String FICHEIRO_TECNICOS = "dados/tecnicos.dat";
    /** Caminho do ficheiro dos pedidos. */
    private static final String FICHEIRO_PEDIDOS = "dados/pedidos.dat";

    /** Esta classe só tem métodos estáticos. */
    private Ficheiros() {
    }

    // GRAVAR: as cinco listas, cada uma no seu ficheiro
    /** Grava as cinco listas, cada uma no seu ficheiro. */
    public static void gravar() {
        new File("dados").mkdir();
        gravarUm(FICHEIRO_CLIENTES, Main.clientes);
        gravarUm(FICHEIRO_PECAS, Main.pecas);
        gravarUm(FICHEIRO_REPARACOES, Main.reparacoes);
        gravarUm(FICHEIRO_TECNICOS, Main.tecnicos);
        gravarUm(FICHEIRO_PEDIDOS, Main.pedidos);
    }

    // POO: SERIALIZACAO (grava objeto com ObjectOutputStream e try-with-resources)
    /**
     * Grava uma lista.
     *
     * @param caminho ficheiro de destino
     * @param lista a lista a gravar
     */
    private static void gravarUm(String caminho, Object lista) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(caminho))) {
            out.writeObject(lista);
        } catch (IOException e) {
            System.out.println("Não consegui gravar " + caminho + ".");
        }
    }

    /** Lê as cinco listas. Se o ficheiro não existir, a lista fica vazia. */
    public static void carregar() {
        Main.clientes = lerLista(FICHEIRO_CLIENTES);
        Main.pecas = lerLista(FICHEIRO_PECAS);
        Main.reparacoes = lerLista(FICHEIRO_REPARACOES);
        Main.tecnicos = lerLista(FICHEIRO_TECNICOS);
        Main.pedidos = lerLista(FICHEIRO_PEDIDOS);
    }

    // POO: SERIALIZACAO (le objeto com ObjectInputStream e try-with-resources)
    /**
     * Lê uma lista gravada.
     *
     * @param caminho ficheiro de origem
     * @param <T> tipo dos objetos da lista
     * @return a lista, vazia se o ficheiro não existir
     */
    @SuppressWarnings("unchecked")
    private static <T> ArrayList<T> lerLista(String caminho) {
        ArrayList<T> lista = new ArrayList<T>();
        File f = new File(caminho);
        if (!f.exists()) {
            return lista;
        }
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(f))) {
            lista = (ArrayList<T>) in.readObject();
        } catch (IOException e) {
            System.out.println("Não consegui ler " + caminho + ".");
        } catch (ClassNotFoundException e) {
            System.out.println("Ficheiro incompatível: " + caminho + ".");
        }
        return lista;
    }
}
