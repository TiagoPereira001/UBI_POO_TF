import java.util.ArrayList;
import java.util.Scanner;

// FICHEIRO: Main.java
// MENU: adicionar e listar. as listas ficam aqui, ainda nao ha gravar em ficheiro.

public class Main {
    private static ArrayList<Cliente> clientes = new ArrayList<Cliente>();
    private static ArrayList<Peca> pecas = new ArrayList<Peca>();
    private static ArrayList<Reparacao> reparacoes = new ArrayList<Reparacao>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean sair = false;
        while (!sair) {
            System.out.println();
            System.out.println("==== Repara Santos ====");
            System.out.println("1. Adicionar cliente");
            System.out.println("2. Listar clientes");
            System.out.println("3. Adicionar peça");
            System.out.println("4. Listar peças");
            System.out.println("5. Adicionar reparação");
            System.out.println("6. Listar reparações");
            System.out.println("7. Mudar estado de uma reparação");
            System.out.println("8. Baixar stock de uma peça");
            System.out.println("0. Sair");
            int opcao = lerInteiro("Opção: ");

            if (opcao == 1) {
                adicionarCliente();
            } else if (opcao == 2) {
                listarClientes();
            } else if (opcao == 3) {
                adicionarPeca();
            } else if (opcao == 4) {
                listarPecas();
            } else if (opcao == 5) {
                adicionarReparacao();
            } else if (opcao == 6) {
                listarReparacoes();
            } else if (opcao == 7) {
                mudarEstado();
            } else if (opcao == 8) {
                baixarStock();
            } else if (opcao == 0) {
                sair = true;
                System.out.println("Até à próxima.");
            } else {
                System.out.println("Opção desconhecida.");
            }
        }
    }

    private static void adicionarCliente() {
        String nome = lerTexto("Nome: ");
        String telefone = lerTexto("Telefone: ");
        if (nome.equals("") || telefone.equals("")) {
            System.out.println("Nome e telefone não podem ficar vazios.");
            return;
        }
        clientes.add(new Cliente(nome, telefone));
        System.out.println("Cliente adicionado.");
    }

    private static void listarClientes() {
        if (clientes.isEmpty()) {
            System.out.println("Ainda não há clientes.");
            return;
        }
        for (int i = 0; i < clientes.size(); i++) {
            System.out.println((i + 1) + ". " + clientes.get(i));
        }
    }

    private static void adicionarPeca() {
        String nome = lerTexto("Nome da peça: ");
        double preco = lerDouble("Preço: ");
        int quantidade = lerInteiro("Stock: ");
        if (nome.equals("") || preco <= 0 || quantidade < 0) {
            System.out.println("Dados da peça inválidos.");
            return;
        }
        pecas.add(new Peca(nome, preco, quantidade));
        System.out.println("Peça adicionada.");
    }

    private static void listarPecas() {
        if (pecas.isEmpty()) {
            System.out.println("Ainda não há peças.");
            return;
        }
        for (int i = 0; i < pecas.size(); i++) {
            System.out.println((i + 1) + ". " + pecas.get(i));
        }
    }

    private static void adicionarReparacao() {
        String aparelho = lerTexto("Aparelho e avaria: ");
        String nomeCliente = lerTexto("Nome do cliente: ");
        if (aparelho.equals("") || nomeCliente.equals("")) {
            System.out.println("Aparelho e cliente não podem ficar vazios.");
            return;
        }
        reparacoes.add(new Reparacao(aparelho, nomeCliente));
        System.out.println("Reparação adicionada, estado recebida.");
    }

    private static void listarReparacoes() {
        if (reparacoes.isEmpty()) {
            System.out.println("Ainda não há reparações.");
            return;
        }
        for (int i = 0; i < reparacoes.size(); i++) {
            System.out.println((i + 1) + ". " + reparacoes.get(i));
        }
    }

    private static void mudarEstado() {
        listarReparacoes();
        if (reparacoes.isEmpty()) {
            return;
        }
        int numero = lerInteiro("Número da reparação: ");
        if (numero < 1 || numero > reparacoes.size()) {
            System.out.println("Esse número não existe.");
            return;
        }
        String estado = lerTexto("Novo estado: ");
        if (estado.equals("")) {
            System.out.println("Estado vazio.");
            return;
        }
        reparacoes.get(numero - 1).setEstado(estado);
        System.out.println(reparacoes.get(numero - 1));
    }

    private static void baixarStock() {
        listarPecas();
        if (pecas.isEmpty()) {
            return;
        }
        int numero = lerInteiro("Número da peça: ");
        if (numero < 1 || numero > pecas.size()) {
            System.out.println("Esse número não existe.");
            return;
        }
        int qtd = lerInteiro("Quantidade a baixar: ");
        Peca peca = pecas.get(numero - 1);
        if (peca.baixar(qtd)) {
            System.out.println(peca);
        } else {
            System.out.println("Não deu. Stock insuficiente ou quantidade inválida.");
        }
    }

    private static String lerTexto(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static int lerInteiro(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(lerTexto(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Tem de ser um número inteiro.");
            }
        }
    }

    private static double lerDouble(String prompt) {
        while (true) {
            String texto = lerTexto(prompt).replace(',', '.');
            try {
                return Double.parseDouble(texto);
            } catch (NumberFormatException e) {
                System.out.println("Tem de ser um número.");
            }
        }
    }
}
