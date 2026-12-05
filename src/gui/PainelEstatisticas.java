package gui;

import app.Estatisticas;
import java.awt.BorderLayout;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;

// herança: o painel é um JPanel
/**
 * Separador das estatísticas. Mostra o mesmo texto da opção 13,
 * que vem de {@link Estatisticas}.
 *
 * @author Tiago Bolota
 * @author Tiago Pereira
 * @version 1.0
 * @since 2026-12-03
 * @see Janela
 */
public final class PainelEstatisticas extends JPanel {
    /** As classes do Swing são Serializable e o Java pede este número. */
    private static final long serialVersionUID = 1L;

    /** Texto das estatísticas. */
    private final JTextArea lista = Componentes.criarLista();

    /** Monta o texto e o botão de atualizar. */
    public PainelEstatisticas() {
        super(new BorderLayout(8, 8));
        setBorder(new EmptyBorder(10, 10, 10, 10));
        JPanel caixa = Componentes.painelSecao("Estatísticas");
        caixa.add(new JScrollPane(lista), BorderLayout.CENTER);
        add(caixa, BorderLayout.CENTER);
        add(Componentes.botao("Atualizar estatísticas", e -> atualizar()), BorderLayout.SOUTH);
    }

    /** Volta a escrever o texto das estatísticas. */
    public void atualizar() {
        lista.setText(Estatisticas.textoEstatisticas());
        lista.setCaretPosition(0);
    }
}
