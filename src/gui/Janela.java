package gui;

import java.awt.Dimension;
import javax.swing.JFrame;
import javax.swing.JTabbedPane;
import javax.swing.SwingUtilities;

// FICHEIRO: Janela.java
// MENU: os separadores seguem a ordem do menu principal.
// POO: HERANCA (extends JFrame)

/**
 * Janela da oficina Repara Santos.
 * Junta os cinco separadores pela ordem do menu. Cada painel trata do seu grupo.
 * Fechar a janela não fecha o menu.
 *
 * @author Tiago Bolota
 * @author Tiago Pereira
 * @version 3.0
 * @since 2026-11-30
 * @see app.Main
 * @see PainelClientes
 * @see PainelReparacoes
 * @see PainelTecnicos
 * @see PainelPecas
 * @see PainelEstatisticas
 */
public class Janela extends JFrame {
    /** Versão da classe gravada em ficheiro. */
    private static final long serialVersionUID = 1L;

    /** Separadores da janela. */
    private final JTabbedPane separadores = new JTabbedPane();
    /** Separador dos clientes. */
    private final PainelClientes clientes = new PainelClientes();
    /** Separador das reparações. */
    private final PainelReparacoes reparacoes = new PainelReparacoes();
    /** Separador dos técnicos. */
    private final PainelTecnicos tecnicos = new PainelTecnicos();
    /** Separador das peças e dos pedidos. */
    private final PainelPecas pecas = new PainelPecas();
    /** Separador das estatísticas. */
    private final PainelEstatisticas estatisticas = new PainelEstatisticas();

    /** Monta a janela com cinco separadores pela ordem do menu. */
    public Janela() {
        super("Repara Santos");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        separadores.addTab("Clientes", clientes);
        separadores.addTab("Reparações", reparacoes);
        separadores.addTab("Técnicos", tecnicos);
        separadores.addTab("Peças e fornecedores", pecas);
        separadores.addTab("Estatísticas", estatisticas);
        separadores.addChangeListener(e -> atualizarSeparador());
        setContentPane(separadores);
        setPreferredSize(new Dimension(1240, 690));
        pack();
        // mínimo mais baixo para caber em ecrãs pequenos; o layout redimensiona com a janela
        setMinimumSize(new Dimension(900, 560));
        setLocationRelativeTo(null);
        clientes.atualizar();
        reparacoes.atualizar();
        tecnicos.atualizar();
        pecas.atualizar();
        estatisticas.atualizar();
    }

    /** Abre a janela sem bloquear o menu da consola. */
    public static void abrir() {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new Janela().setVisible(true);
            }
        });
    }

    /** Atualiza o separador que está à vista. */
    private void atualizarSeparador() {
        int indice = separadores.getSelectedIndex();
        if (indice == 0) {
            clientes.atualizar();
        } else if (indice == 1) {
            reparacoes.atualizar();
        } else if (indice == 2) {
            tecnicos.atualizar();
        } else if (indice == 3) {
            pecas.atualizar();
        } else if (indice == 4) {
            estatisticas.atualizar();
        }
    }
}
