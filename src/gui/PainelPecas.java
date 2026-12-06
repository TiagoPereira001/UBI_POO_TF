package gui;

import app.Main;
import app.Teclado;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.JComboBox;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import modelo.Peca;
import modelo.PedidoPeca;
import persistencia.Ficheiros;

// herança: o painel é um JPanel
/**
 * Separador das peças. Aqui mexemos no stock e no preço, juntamos
 * peças novas e tratamos dos pedidos aos fornecedores.
 *
 * @author Tiago Bolota
 * @author Tiago Pereira
 * @version 1.0
 * @since 2026-12-03
 * @see Janela
 */
public final class PainelPecas extends JPanel {
    /** As classes do Swing são Serializable e o Java pede este número. */
    private static final long serialVersionUID = 1L;

    /** Lista de peças em stock. */
    private final JTextArea listaPecas = Componentes.criarLista();
    /** Lista de pedidos a fornecedores. */
    private final JTextArea listaPedidos = Componentes.criarLista();
    /** Peça a que vamos mudar o stock ou o preço. */
    private final JComboBox<Peca> pecaDeStock = new JComboBox<Peca>();
    /** Quantidade de stock a alterar. */
    private final JTextField quantidadeStock = new JTextField();
    /** Novo preço da peça selecionada. */
    private final JTextField novoPreco = new JTextField();
    /** Nome da nova peça. */
    private final JTextField nomeNovaPeca = new JTextField();
    /** Quantidade inicial da nova peça. */
    private final JTextField quantidadeNovaPeca = new JTextField();
    /** Preço da nova peça. */
    private final JTextField precoNovaPeca = new JTextField();
    /** Nome da peça pedida ao fornecedor. */
    private final JTextField nomePecaPedido = new JTextField();
    /** Quantidade de peças pedida. */
    private final JTextField quantidadePedido = new JTextField();
    /** Fornecedor do pedido. */
    private final JTextField fornecedorPedido = new JTextField();
    /** Preço unitário do pedido. */
    private final JTextField precoUnitarioPedido = new JTextField();
    /** Número do pedido que vai ser recebido. */
    private final JComboBox<Integer> numeroPedido = new JComboBox<Integer>();
    /** Peça que recebe as unidades do pedido. */
    private final JComboBox<Peca> pecaDoPedido = new JComboBox<Peca>();

    /** Monta as listas e os quatro formulários. */
    public PainelPecas() {
        super(new BorderLayout(8, 8));
        setBorder(new EmptyBorder(10, 10, 10, 10));

        JPanel listas = new JPanel(new GridLayout(1, 2, 10, 0));
        JPanel caixaPecas = Componentes.painelSecao("Peças em stock");
        caixaPecas.add(new JScrollPane(listaPecas), BorderLayout.CENTER);
        JPanel caixaPedidos = Componentes.painelSecao("Pedidos a fornecedores");
        caixaPedidos.add(new JScrollPane(listaPedidos), BorderLayout.CENTER);
        listas.add(caixaPecas);
        listas.add(caixaPedidos);

        JPanel stock = Componentes.painelSecao("Stock e preço de uma peça");
        JPanel camposStock = new JPanel(new GridLayout(3, 2, 6, 5));
        Componentes.adicionarCampo(camposStock, "Peça:", pecaDeStock);
        Componentes.adicionarCampo(camposStock, "Quantidade:", quantidadeStock);
        Componentes.adicionarCampo(camposStock, "Novo preço (eur):", novoPreco);
        JPanel botoesStock = new JPanel(new GridLayout(3, 1, 0, 4));
        botoesStock.add(Componentes.botao("Baixar stock", e -> mudarStock(true)));
        botoesStock.add(Componentes.botao("Aumentar stock", e -> mudarStock(false)));
        botoesStock.add(Componentes.botao("Mudar preço", e -> mudarPreco()));
        stock.add(camposStock, BorderLayout.NORTH);
        stock.add(botoesStock, BorderLayout.SOUTH);

        JPanel novaPeca = Componentes.painelSecao("Adicionar peça");
        JPanel camposNovaPeca = new JPanel(new GridLayout(3, 2, 6, 5));
        Componentes.adicionarCampo(camposNovaPeca, "Nome:", nomeNovaPeca);
        Componentes.adicionarCampo(camposNovaPeca, "Preço (eur):", precoNovaPeca);
        Componentes.adicionarCampo(camposNovaPeca, "Stock:", quantidadeNovaPeca);
        novaPeca.add(camposNovaPeca, BorderLayout.NORTH);
        novaPeca.add(Componentes.botao("Adicionar peça", e -> adicionarPeca()), BorderLayout.SOUTH);

        JPanel pedido = Componentes.painelSecao("Novo pedido");
        JPanel camposPedido = new JPanel(new GridLayout(4, 2, 6, 5));
        Componentes.adicionarCampo(camposPedido, "Nome da peça:", nomePecaPedido);
        Componentes.adicionarCampo(camposPedido, "Quantidade:", quantidadePedido);
        Componentes.adicionarCampo(camposPedido, "Fornecedor:", fornecedorPedido);
        Componentes.adicionarCampo(camposPedido, "Preço unitário (eur):", precoUnitarioPedido);
        pedido.add(camposPedido, BorderLayout.NORTH);
        pedido.add(Componentes.botao("Adicionar pedido", e -> adicionarPedido()), BorderLayout.SOUTH);

        JPanel receber = Componentes.painelSecao("Receber pedido");
        JPanel camposReceber = new JPanel(new GridLayout(2, 2, 6, 5));
        Componentes.adicionarCampo(camposReceber, "N.º pedido:", numeroPedido);
        Componentes.adicionarCampo(camposReceber, "Peça a aumentar:", pecaDoPedido);
        receber.add(camposReceber, BorderLayout.NORTH);
        receber.add(Componentes.botao("Receber pedido", e -> receberPedido()), BorderLayout.SOUTH);

        JPanel gestaoPecas = new JPanel(new GridLayout(1, 4, 8, 0));
        gestaoPecas.add(stock);
        gestaoPecas.add(novaPeca);
        gestaoPecas.add(pedido);
        gestaoPecas.add(receber);

        JSplitPane divisao = new JSplitPane(JSplitPane.VERTICAL_SPLIT, listas, gestaoPecas);
        divisao.setResizeWeight(0.48);
        divisao.setBorder(null);
        add(divisao, BorderLayout.CENTER);
    }

    /** Volta a escrever as peças, os pedidos e as caixas de escolha. */
    public void atualizar() {
        StringBuilder pecas = new StringBuilder();
        if (Main.pecas.isEmpty()) {
            pecas.append("Ainda não há peças.");
        } else {
            for (int i = 0; i < Main.pecas.size(); i++) {
                pecas.append(i + 1).append(". ").append(Main.pecas.get(i)).append("\n");
            }
        }
        listaPecas.setText(pecas.toString());
        listaPecas.setCaretPosition(0);

        StringBuilder pedidos = new StringBuilder();
        if (Main.pedidos.isEmpty()) {
            pedidos.append("Ainda não há pedidos.");
        } else {
            for (int i = 0; i < Main.pedidos.size(); i++) {
                pedidos.append(i + 1).append(". ").append(Main.pedidos.get(i)).append("\n");
            }
        }
        listaPedidos.setText(pedidos.toString());
        listaPedidos.setCaretPosition(0);

        pecaDeStock.removeAllItems();
        pecaDoPedido.removeAllItems();
        for (int i = 0; i < Main.pecas.size(); i++) {
            pecaDeStock.addItem(Main.pecas.get(i));
            pecaDoPedido.addItem(Main.pecas.get(i));
        }
        numeroPedido.removeAllItems();
        for (int i = 0; i < Main.pedidos.size(); i++) {
            numeroPedido.addItem(i + 1);
        }
    }

    /** Adiciona uma peça ao stock depois de validar os campos. */
    private void adicionarPeca() {
        String nome = nomeNovaPeca.getText().trim();
        String preco = precoNovaPeca.getText().trim();
        String stock = quantidadeNovaPeca.getText().trim();
        String erro = Teclado.erroVazio(nome, "O nome não pode ficar vazio.");
        if (erro == null) {
            erro = Teclado.erroPreco(preco);
        }
        if (erro == null) {
            erro = Teclado.erroQuantidade(stock, "O stock tem de ser maior que zero.");
        }
        if (Componentes.mostrarErro(this, erro)) {
            return;
        }
        Main.pecas.add(new Peca(nome, Teclado.numeroDecimal(preco), Integer.parseInt(stock)));
        Ficheiros.gravar();
        Componentes.limpar(nomeNovaPeca, precoNovaPeca, quantidadeNovaPeca);
        atualizar();
    }

    /**
     * Baixa ou aumenta o stock da peça selecionada.
     *
     * @param baixar true para baixar e false para aumentar
     */
    private void mudarStock(boolean baixar) {
        Peca peca = (Peca) pecaDeStock.getSelectedItem();
        if (peca == null) {
            Componentes.avisar(this, "Ainda não há peças.");
            return;
        }
        String motivo = "A quantidade tem de ser maior que zero.";
        Integer quantidade = quantidadeValidada(quantidadeStock.getText().trim(), motivo);
        if (quantidade == null) {
            return;
        }
        boolean alterou;
        if (baixar) {
            alterou = peca.baixar(quantidade);
        } else {
            alterou = peca.aumentar(quantidade);
        }
        if (!alterou) {
            if (baixar) {
                Componentes.avisar(this, "Não pode ficar negativo. Stock atual: " + peca.getQuantidade() + ".");
            } else {
                Componentes.avisar(this, motivo);
            }
            return;
        }
        Ficheiros.gravar();
        Componentes.limpar(quantidadeStock);
        atualizar();
    }

    /** Muda o preço da peça selecionada. */
    private void mudarPreco() {
        Peca peca = (Peca) pecaDeStock.getSelectedItem();
        if (peca == null) {
            Componentes.avisar(this, "Ainda não há peças.");
            return;
        }
        String texto = novoPreco.getText().trim();
        String erro = Teclado.erroPreco(texto);
        if (Componentes.mostrarErro(this, erro)) {
            return;
        }
        if (!peca.setPreco(Teclado.numeroDecimal(texto))) {
            Componentes.avisar(this, "O preço tem de ser maior que zero.");
            return;
        }
        Ficheiros.gravar();
        Componentes.limpar(novoPreco);
        atualizar();
    }

    /** Cria um pedido a um fornecedor. */
    private void adicionarPedido() {
        String nome = nomePecaPedido.getText().trim();
        String quantidadeTexto = quantidadePedido.getText().trim();
        String fornecedor = fornecedorPedido.getText().trim();
        String preco = precoUnitarioPedido.getText().trim();
        String erro = Teclado.erroVazio(nome, "O nome não pode ficar vazio.");
        if (erro == null) {
            erro = Teclado.erroQuantidade(quantidadeTexto, "A quantidade tem de ser maior que zero.");
        }
        if (erro == null) {
            erro = Teclado.erroVazio(fornecedor, "O fornecedor não pode ficar vazio.");
        }
        if (erro == null) {
            erro = Teclado.erroPreco(preco);
        }
        if (Componentes.mostrarErro(this, erro)) {
            return;
        }
        Main.pedidos.add(new PedidoPeca(nome, Integer.parseInt(quantidadeTexto), fornecedor,
            Teclado.numeroDecimal(preco)));
        Ficheiros.gravar();
        Componentes.limpar(nomePecaPedido, quantidadePedido, fornecedorPedido, precoUnitarioPedido);
        atualizar();
    }

    /** Recebe o pedido escolhido e soma as peças ao stock. */
    private void receberPedido() {
        Integer numero = (Integer) numeroPedido.getSelectedItem();
        Peca peca = (Peca) pecaDoPedido.getSelectedItem();
        if (numero == null || numero < 1 || numero > Main.pedidos.size()) {
            Componentes.avisar(this, "Ainda não há pedidos.");
            return;
        }
        if (peca == null) {
            Componentes.avisar(this, "Ainda não há peças.");
            return;
        }
        PedidoPeca pedido = Main.pedidos.get(numero - 1);
        if (pedido.isRecebido()) {
            Componentes.avisar(this, "Esse pedido já foi recebido.");
            return;
        }
        if (!pedido.receber(peca)) {
            Componentes.avisar(this, "Não consegui receber o pedido.");
            return;
        }
        Ficheiros.gravar();
        atualizar();
    }

    /**
     * Lê a quantidade com a mesma regra da consola.
     *
     * @param texto texto introduzido
     * @param motivo mensagem se a quantidade não for positiva
     * @return quantidade positiva, ou null se houver erro
     */
    private Integer quantidadeValidada(String texto, String motivo) {
        String erro = Teclado.erroQuantidade(texto, motivo);
        if (Componentes.mostrarErro(this, erro)) {
            return null;
        }
        return Integer.parseInt(texto);
    }
}
