package gui;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

// FICHEIRO: Componentes.java
// MENU: botoes, linhas e seccoes iguais em todos os separadores

/**
 * Pedaços de ecrã que os separadores usam todos.
 * Assim o botão, a linha e a secção não ficam copiados em cada painel.
 *
 * @author Tiago Bolota
 * @author Tiago Pereira
 * @version 1.0
 * @since 2026-12-03
 */
public class Componentes {
    /** Esta classe só tem métodos estáticos. */
    private Componentes() {
    }

    /**
     * Cria um botão ligado à ação indicada.
     *
     * @param texto texto do botão
     * @param acao o que acontece quando se carrega no botão
     * @return botão
     */
    static JButton botao(String texto, ActionListener acao) {
        JButton botao = new JButton(texto);
        botao.addActionListener(acao);
        return botao;
    }

    /**
     * Cria uma linha encostada à esquerda que começa por um rótulo.
     *
     * @param texto texto do rótulo
     * @return a linha, pronta para lhe juntar campos e botões
     */
    static JPanel novaLinha(String texto) {
        JPanel linha = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 2));
        JLabel rotulo = new JLabel(texto);
        rotulo.setPreferredSize(new Dimension(130, 24));
        linha.add(rotulo);
        return linha;
    }

    /**
     * Adiciona um rótulo e o campo a um formulário.
     *
     * @param painel painel do formulário
     * @param texto texto do rótulo
     * @param campo campo associado ao rótulo
     */
    static void adicionarCampo(JPanel painel, String texto, JComponent campo) {
        painel.add(new JLabel(texto));
        painel.add(campo);
    }

    /**
     * Cria uma secção com título e espaço interior.
     *
     * @param titulo título da secção
     * @return secção com título
     */
    static JPanel painelSecao(String titulo) {
        JPanel painel = new JPanel(new BorderLayout(6, 8));
        painel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createTitledBorder(titulo), new EmptyBorder(4, 6, 6, 6)));
        return painel;
    }

    /**
     * Cria uma lista de texto só de leitura.
     *
     * @return lista de texto
     */
    static JTextArea criarLista() {
        JTextArea lista = new JTextArea();
        lista.setEditable(false);
        lista.setLineWrap(true);
        lista.setWrapStyleWord(true);
        lista.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        lista.setBorder(new EmptyBorder(8, 8, 8, 8));
        return lista;
    }

    /**
     * Limpa os campos indicados depois de uma operação aceite.
     *
     * @param campos campos a limpar
     */
    static void limpar(JTextField... campos) {
        for (int i = 0; i < campos.length; i++) {
            campos[i].setText("");
        }
    }

    /**
     * Mostra uma mensagem de erro.
     *
     * @param pai janela ou painel onde a mensagem aparece
     * @param mensagem texto do erro
     */
    static void avisar(Component pai, String mensagem) {
        JOptionPane.showMessageDialog(pai, mensagem, "Repara Santos", JOptionPane.ERROR_MESSAGE);
    }

    /**
     * Mostra um erro de validação quando existir.
     *
     * @param pai janela ou painel onde a mensagem aparece
     * @param erro erro devolvido por um método de validação
     * @return true quando houve um erro
     */
    static boolean mostrarErro(Component pai, String erro) {
        if (erro == null) {
            return false;
        }
        avisar(pai, erro);
        return true;
    }
}
