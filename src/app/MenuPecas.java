package app;

import modelo.Peca;
import modelo.PedidoPeca;
import persistencia.Ficheiros;

// FICHEIRO: MenuPecas.java
// MENU: opcoes 9 a 12 (pecas, stock, preco e pedidos a fornecedores)

/**
 * Opções de peças, stock e pedidos do menu (9 a 12).
 *
 * @author Tiago Bolota
 * @author Tiago Pereira
 * @version 1.0
 * @since 2026-12-03
 * @see Main
 * @see Peca
 * @see PedidoPeca
 */
public class MenuPecas {
    /** Esta classe só tem métodos estáticos. */
    private MenuPecas() {
    }

    /** Pede os dados da peça. O 0 volta ao menu sem gravar. */
    static void adicionar() {
        System.out.println("0. Voltar");
        String nome = Teclado.lerObrigatorio("Nome da peça: ", "O nome não pode ficar vazio.");
        if (nome == null) {
            return;
        }
        Double preco = Teclado.lerPreco("Preço: ");
        if (preco == null) {
            return;
        }
        Integer quantidade = Teclado.lerStock("Stock: ");
        if (quantidade == null) {
            return;
        }
        Main.pecas.add(new Peca(nome, preco, quantidade));
        System.out.println("Peça adicionada.");
        Ficheiros.gravar();
    }

    /** Escreve as peças, com o número do ecrã. */
    static void listar() {
        if (Main.pecas.isEmpty()) {
            System.out.println("Ainda não há peças.");
            return;
        }
        for (int i = 0; i < Main.pecas.size(); i++) {
            System.out.println((i + 1) + ". " + Main.pecas.get(i));
        }
    }

    // MENU: na mesma peca da para baixar stock, aumentar stock ou mudar o preco
    /** Na peça escolhida, baixa stock, aumenta stock ou muda o preço. Fica no submenu até 0. */
    static void stockEPreco() {
        listar();
        if (Main.pecas.isEmpty()) {
            return;
        }
        System.out.println("0. Voltar");
        Integer numero = Teclado.lerIndice("Número da peça: ", Main.pecas.size(), "Esse número não existe.");
        if (numero == null) {
            return;
        }
        Peca peca = Main.pecas.get(numero - 1);
        while (true) {
            System.out.println(peca);
            System.out.println("1. Baixar stock");
            System.out.println("2. Aumentar stock");
            System.out.println("3. Mudar preço");
            System.out.println("0. Voltar");
            Integer opcao = Teclado.lerInteiro("Opção: ");
            if (opcao == null) {
                return;
            }
            if (opcao == 1) {
                baixarStock(peca);
            } else if (opcao == 2) {
                aumentarStock(peca);
            } else if (opcao == 3) {
                mudarPrecoDaPeca(peca);
            } else {
                Teclado.outraVez("Opção desconhecida.");
            }
        }
    }

    /**
     * Baixa o stock da peça escolhida.
     *
     * @param peca peça a alterar
     */
    private static void baixarStock(Peca peca) {
        boolean feito = false;
        while (!feito) {
            Integer qtd = Teclado.lerInteiro("Quantidade a baixar: ");
            if (qtd == null) {
                break;
            }
            if (qtd <= 0) {
                Teclado.outraVez("A quantidade tem de ser maior que zero.");
                continue;
            }
            if (!peca.baixar(qtd)) {
                Teclado.outraVez("Não pode ficar negativo. Stock atual: " + peca.getQuantidade() + ".");
                continue;
            }
            feito = true;
        }
        if (feito) {
            Ficheiros.gravar();
        }
    }

    /**
     * Aumenta o stock da peça escolhida.
     *
     * @param peca peça a alterar
     */
    private static void aumentarStock(Peca peca) {
        boolean feito = false;
        while (!feito) {
            Integer qtd = Teclado.lerInteiro("Quantidade a aumentar: ");
            if (qtd == null) {
                break;
            }
            if (peca.aumentar(qtd)) {
                feito = true;
            } else {
                Teclado.outraVez("A quantidade tem de ser maior que zero.");
            }
        }
        if (feito) {
            Ficheiros.gravar();
        }
    }

    /**
     * Muda o preço da peça escolhida.
     *
     * @param peca peça a alterar
     */
    private static void mudarPrecoDaPeca(Peca peca) {
        Double preco = Teclado.lerPreco("Novo preço: ");
        if (preco != null) {
            peca.setPreco(preco);
            Ficheiros.gravar();
        }
    }

    // MENU: novo pedido, listar e receber
    /** Pedidos a fornecedores: criar, listar ou receber. Fica no submenu até 0. */
    static void pedidos() {
        while (true) {
            System.out.println("1. Novo pedido");
            System.out.println("2. Listar pedidos");
            System.out.println("3. Receber pedido");
            System.out.println("0. Voltar");
            Integer opcao = Teclado.lerInteiro("Opção: ");
            if (opcao == null) {
                return;
            }
            if (opcao == 1) {
                novoPedido();
                continue;
            }
            if (opcao == 2) {
                listarPedidos();
                continue;
            }
            if (opcao == 3) {
                receberPedido();
                continue;
            }
            Teclado.outraVez("Opção desconhecida.");
        }
    }

    /** Pede os dados do pedido. O 0 cancela e volta ao submenu. */
    private static void novoPedido() {
        System.out.println("0. Voltar");
        String nome = Teclado.lerObrigatorio("Nome da peça: ", "O nome não pode ficar vazio.");
        if (nome == null) {
            return;
        }
        Integer quantidade = Teclado.lerStock("Quantidade: ");
        if (quantidade == null) {
            return;
        }
        String fornecedor = Teclado.lerObrigatorio("Fornecedor: ", "O fornecedor não pode ficar vazio.");
        if (fornecedor == null) {
            return;
        }
        Double preco = Teclado.lerPreco("Preço unitário: ");
        if (preco == null) {
            return;
        }
        Main.pedidos.add(new PedidoPeca(nome, quantidade, fornecedor, preco));
        System.out.println("Pedido adicionado.");
        Ficheiros.gravar();
    }

    /** Escreve os pedidos, com o número do ecrã. */
    private static void listarPedidos() {
        if (Main.pedidos.isEmpty()) {
            System.out.println("Ainda não há pedidos.");
            return;
        }
        for (int i = 0; i < Main.pedidos.size(); i++) {
            System.out.println((i + 1) + ". " + Main.pedidos.get(i));
        }
    }

    /** Recebe o pedido escolhido e aumenta o stock da peça escolhida. */
    private static void receberPedido() {
        boolean haPorReceber = false;
        for (int i = 0; i < Main.pedidos.size(); i++) {
            if (!Main.pedidos.get(i).isRecebido()) {
                haPorReceber = true;
                break;
            }
        }
        if (!haPorReceber) {
            System.out.println("Ainda não há pedidos por receber. Faz um na opção 1.");
            return;
        }
        listarPedidos();
        System.out.println("0. Voltar");
        Integer numPed = Teclado.lerIndice("Número do pedido: ", Main.pedidos.size(), "Esse número não existe.");
        if (numPed == null) {
            return;
        }
        PedidoPeca pedido = Main.pedidos.get(numPed - 1);
        if (pedido.isRecebido()) {
            System.out.println("Esse pedido já foi recebido.");
            return;
        }
        if (Main.pecas.isEmpty()) {
            System.out.println("Ainda não há peças. Adiciona uma na opção 9.");
            return;
        }
        listar();
        System.out.println("0. Voltar");
        Integer numPeca = Teclado.lerIndice("Número da peça a aumentar: ", Main.pecas.size(), "Esse número não existe.");
        if (numPeca == null) {
            return;
        }
        Peca peca = Main.pecas.get(numPeca - 1);
        if (!pedido.receber(peca)) {
            Teclado.outraVez("Não consegui receber o pedido.");
            return;
        }
        System.out.println(pedido);
        System.out.println(peca);
        Ficheiros.gravar();
    }
}
