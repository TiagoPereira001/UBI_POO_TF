import java.awt.BorderLayout;
import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

// FICHEIRO: Janela.java
// MENU: a janela faz o mesmo que o menu, com Swing, o exemplo do enunciado.

/**
 * Janela simples da oficina.
 * <p>
 * O enunciado dá o Swing como exemplo de interface gráfica. Esta janela
 * usa as mesmas listas e as mesmas verificações do {@link Main}. Fechar
 * a janela não fecha o menu.
 *
 * @author Tiago Bolota
 * @author Tiago Pereira
 * @version 1.0
 * @since 2026-11-23
 */
public class Janela extends JFrame {
    /** Marca da versão gravada. */
    private static final long serialVersionUID = 1L;

    /** Texto com as três listas. */
    private JTextArea lista;

    /**
     * Monta a janela com os campos de cliente, peça e reparação.
     */
    public Janela() {
        super("Repara Santos");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        lista = new JTextArea(14, 60);
        lista.setEditable(false);
        add(new JScrollPane(lista), BorderLayout.CENTER);
        add(formularios(), BorderLayout.SOUTH);
        pack();
        setLocationRelativeTo(null);
        atualizar();
    }

    /**
     * Abre a janela sem bloquear o menu.
     */
    public static void abrir() {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new Janela().setVisible(true);
            }
        });
    }

    /**
     * Monta o painel de baixo, com os três formulários.
     *
     * @return o painel de baixo, com os três formulários
     */
    private JPanel formularios() {
        JPanel baixo = new JPanel(new BorderLayout());
        baixo.add(painelCliente(), BorderLayout.NORTH);
        baixo.add(painelPeca(), BorderLayout.CENTER);
        baixo.add(painelReparacao(), BorderLayout.SOUTH);
        return baixo;
    }

    /**
     * Monta os campos para adicionar um cliente.
     *
     * @return os campos para adicionar um cliente
     */
    private JPanel painelCliente() {
        final JTextField nome = new JTextField(10);
        final JTextField telefone = new JTextField(8);
        final JTextField nif = new JTextField(8);
        final JTextField morada = new JTextField(12);
        JButton botao = new JButton("Adicionar cliente");
        botao.addActionListener(e -> adicionarCliente(nome, telefone, nif, morada));
        JPanel painel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        painel.add(new JLabel("Cliente"));
        painel.add(nome);
        painel.add(telefone);
        painel.add(nif);
        painel.add(morada);
        painel.add(botao);
        return painel;
    }

    /**
     * Monta os campos da peça: criar, baixar, aumentar e mudar o preço.
     *
     * @return os campos da peça: criar, baixar, aumentar e mudar o preço
     */
    private JPanel painelPeca() {
        final JTextField nome = new JTextField(8);
        final JTextField preco = new JTextField(5);
        final JTextField stock = new JTextField(4);
        final JTextField numero = new JTextField(3);
        final JTextField qtd = new JTextField(4);
        final JTextField novoPreco = new JTextField(5);
        JButton criar = new JButton("Adicionar peça");
        JButton baixar = new JButton("Baixar");
        JButton aumentar = new JButton("Aumentar");
        JButton mudar = new JButton("Mudar preço");
        criar.addActionListener(e -> adicionarPeca(nome, preco, stock));
        baixar.addActionListener(e -> mudarStock(numero, qtd, true));
        aumentar.addActionListener(e -> mudarStock(numero, qtd, false));
        mudar.addActionListener(e -> mudarPreco(numero, novoPreco));
        JPanel painel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        painel.add(new JLabel("Peça"));
        painel.add(nome);
        painel.add(preco);
        painel.add(stock);
        painel.add(criar);
        painel.add(new JLabel("N.º"));
        painel.add(numero);
        painel.add(qtd);
        painel.add(baixar);
        painel.add(aumentar);
        painel.add(novoPreco);
        painel.add(mudar);
        return painel;
    }

    /**
     * Monta os campos da reparação e da mudança de estado.
     *
     * @return os campos da reparação e da mudança de estado
     */
    private JPanel painelReparacao() {
        final JTextField aparelho = new JTextField(12);
        final JTextField cliente = new JTextField(10);
        final JTextField data = new JTextField(8);
        final JTextField numero = new JTextField(3);
        final JComboBox<String> estado = new JComboBox<String>(Reparacao.ESTADOS);
        JButton criar = new JButton("Adicionar reparação");
        JButton mudar = new JButton("Mudar estado");
        criar.addActionListener(e -> adicionarReparacao(aparelho, cliente, data));
        mudar.addActionListener(e -> mudarEstado(numero, estado));
        JPanel painel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        painel.add(new JLabel("Reparação"));
        painel.add(aparelho);
        painel.add(cliente);
        painel.add(data);
        painel.add(criar);
        painel.add(new JLabel("N.º"));
        painel.add(numero);
        painel.add(estado);
        painel.add(mudar);
        return painel;
    }

    /**
     * Adiciona o cliente se os quatro campos servirem.
     *
     * @param nome campo do nome
     * @param telefone campo do telemóvel
     * @param nif campo do NIF
     * @param morada campo da morada
     */
    private void adicionarCliente(JTextField nome, JTextField telefone, JTextField nif, JTextField morada) {
        String erro = Main.erroNome(nome.getText().trim());
        if (erro == null) {
            erro = Main.erroTelemovel(telefone.getText().trim());
        }
        if (erro == null) {
            erro = Main.erroNif(nif.getText().trim());
        }
        if (erro == null) {
            erro = Main.erroVazio(morada.getText().trim(), "A morada não pode ficar vazia.");
        }
        if (erro != null) {
            avisar(erro);
            return;
        }
        Main.clientes.add(new Cliente(
            nome.getText().trim(),
            Long.parseLong(telefone.getText().trim()),
            nif.getText().trim(),
            morada.getText().trim()));
        Main.gravar();
        limpar(nome, telefone, nif, morada);
        atualizar();
    }

    /**
     * Adiciona a peça se o nome, o preço e o stock servirem.
     *
     * @param nome campo do nome
     * @param preco campo do preço
     * @param stock campo do stock
     */
    private void adicionarPeca(JTextField nome, JTextField preco, JTextField stock) {
        String erro = Main.erroVazio(nome.getText().trim(), "O nome não pode ficar vazio.");
        if (erro == null) {
            erro = Main.erroPreco(preco.getText().trim());
        }
        if (erro == null) {
            erro = Main.erroQuantidade(stock.getText().trim(), "O stock tem de ser maior que zero.");
        }
        if (erro != null) {
            avisar(erro);
            return;
        }
        Main.pecas.add(new Peca(
            nome.getText().trim(),
            Main.numeroDecimal(preco.getText().trim()),
            Integer.parseInt(stock.getText().trim())));
        Main.gravar();
        limpar(nome, preco, stock);
        atualizar();
    }

    /**
     * Baixa ou aumenta o stock da peça indicada pelo número do ecrã.
     *
     * @param numero campo com a posição, a começar em 1
     * @param qtd campo da quantidade
     * @param baixar {@code true} para baixar, {@code false} para aumentar
     */
    private void mudarStock(JTextField numero, JTextField qtd, boolean baixar) {
        Peca peca = pecaDoCampo(numero);
        if (peca == null) {
            return;
        }
        String erro = Main.erroQuantidade(qtd.getText().trim(), "A quantidade tem de ser maior que zero.");
        if (erro != null) {
            avisar(erro);
            return;
        }
        int quantidade = Integer.parseInt(qtd.getText().trim());
        boolean ok = baixar ? peca.baixar(quantidade) : peca.aumentar(quantidade);
        if (!ok) {
            if (baixar) {
                avisar("Não pode ficar negativo. Stock atual: " + peca.getQuantidade() + ".");
            } else {
                avisar("A quantidade tem de ser maior que zero.");
            }
            return;
        }
        Main.gravar();
        limpar(qtd);
        atualizar();
    }

    /**
     * Muda o preço da peça indicada.
     *
     * @param numero campo com a posição, a começar em 1
     * @param preco campo do preço novo
     */
    private void mudarPreco(JTextField numero, JTextField preco) {
        Peca peca = pecaDoCampo(numero);
        if (peca == null) {
            return;
        }
        String erro = Main.erroPreco(preco.getText().trim());
        if (erro != null) {
            avisar(erro);
            return;
        }
        peca.setPreco(Main.numeroDecimal(preco.getText().trim()));
        Main.gravar();
        limpar(preco);
        atualizar();
    }

    /**
     * Adiciona a reparação se o aparelho, o nome e a data servirem.
     *
     * @param aparelho campo do aparelho
     * @param cliente campo do nome do cliente
     * @param data campo da data limite
     */
    private void adicionarReparacao(JTextField aparelho, JTextField cliente, JTextField data) {
        String erro = Main.erroVazio(aparelho.getText().trim(), "O aparelho não pode ficar vazio.");
        if (erro == null) {
            erro = Main.erroNome(cliente.getText().trim());
        }
        if (erro == null) {
            erro = Main.erroClienteLista(cliente.getText().trim());
        }
        if (erro == null) {
            erro = Main.erroData(data.getText().trim());
        }
        if (erro != null) {
            avisar(erro);
            return;
        }
        Main.reparacoes.add(new Reparacao(
            aparelho.getText().trim(),
            cliente.getText().trim(),
            data.getText().trim()));
        Main.gravar();
        limpar(aparelho, cliente, data);
        atualizar();
    }

    /**
     * Muda o estado da reparação escolhida na lista.
     *
     * @param numero campo com a posição, a começar em 1
     * @param estado lista dos estados
     */
    private void mudarEstado(JTextField numero, JComboBox<String> estado) {
        int indice = indiceDe(numero.getText().trim(), Main.reparacoes.size(), "Essa reparação não existe.");
        if (indice < 0) {
            return;
        }
        Main.reparacoes.get(indice).setEstado((String) estado.getSelectedItem());
        Main.gravar();
        atualizar();
    }

    /**
     * Obtém a peça pelo número escrito no campo.
     *
     * @param numero campo com a posição
     * @return a peça, ou {@code null} se o número não existir
     */
    private Peca pecaDoCampo(JTextField numero) {
        int indice = indiceDe(numero.getText().trim(), Main.pecas.size(), "Essa peça não existe.");
        if (indice < 0) {
            return null;
        }
        return Main.pecas.get(indice);
    }

    /**
     * Converte o texto num índice da lista, a começar em 0.
     *
     * @param texto o que foi escrito
     * @param tamanho tamanho da lista
     * @param aviso frase se o número não existir
     * @return a posição a começar em 0, ou -1
     */
    private int indiceDe(String texto, int tamanho, String aviso) {
        String erro = Main.erroQuantidade(texto, "Esse número não existe.");
        if (erro != null) {
            avisar("Esse número não existe.");
            return -1;
        }
        int numero = Integer.parseInt(texto);
        if (numero < 1 || numero > tamanho) {
            avisar(aviso);
            return -1;
        }
        return numero - 1;
    }

    /**
     * Volta a escrever as três listas.
     */
    private void atualizar() {
        StringBuilder texto = new StringBuilder();
        texto.append("Clientes\n");
        escrever(texto, Main.clientes);
        texto.append("\nPeças\n");
        escrever(texto, Main.pecas);
        texto.append("\nReparações\n");
        escrever(texto, Main.reparacoes);
        lista.setText(texto.toString());
    }

    /**
     * Escreve a lista no texto, com o número do ecrã.
     *
     * @param texto onde se escreve
     * @param itens lista a mostrar, com o número do ecrã
     */
    private void escrever(StringBuilder texto, java.util.List<?> itens) {
        if (itens.isEmpty()) {
            texto.append("(vazio)\n");
            return;
        }
        for (int i = 0; i < itens.size(); i++) {
            texto.append(i + 1).append(". ").append(itens.get(i)).append("\n");
        }
    }

    /**
     * Esvazia os campos depois de gravar.
     *
     * @param campos campos a esvaziar depois de gravar
     */
    private void limpar(JTextField... campos) {
        for (int i = 0; i < campos.length; i++) {
            campos[i].setText("");
        }
    }

    /**
     * Mostra uma mensagem de erro.
     *
     * @param mensagem o que correu mal
     */
    private void avisar(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem);
    }
}
