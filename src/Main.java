import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Scanner;

// FICHEIRO: Main.java
// MENU: adicionar, listar, estado, stock e preco.
// GRAVAR: dados/clientes.dat, dados/pecas.dat, dados/reparacoes.dat

public class Main {
    private static final String FICHEIRO_CLIENTES = "dados/clientes.dat";
    private static final String FICHEIRO_PECAS = "dados/pecas.dat";
    private static final String FICHEIRO_REPARACOES = "dados/reparacoes.dat";

    private static ArrayList<Cliente> clientes = new ArrayList<Cliente>();
    private static ArrayList<Peca> pecas = new ArrayList<Peca>();
    private static ArrayList<Reparacao> reparacoes = new ArrayList<Reparacao>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        carregar();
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
            System.out.println("8. Stock e preço de uma peça");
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
                stockEPreco();
            } else if (opcao == 0) {
                gravar();
                sair = true;
                System.out.println("Até à próxima.");
            } else {
                System.out.println("Opção desconhecida.");
            }
        }
    }

    private static void adicionarCliente() {
        String nome = lerTexto("Nome: ");
        if (!nomeValido(nome)) {
            System.out.println("O nome só pode ter letras, espaços e hífen.");
            return;
        }
        long telefone = lerTelemovel();
        String nif = lerTexto("NIF: ");
        if (!digitosCertos(nif, 9)) {
            System.out.println("O NIF tem de ter 9 dígitos.");
            return;
        }
        String morada = lerTexto("Morada: ");
        if (morada.equals("")) {
            System.out.println("A morada não pode ficar vazia.");
            return;
        }
        clientes.add(new Cliente(nome, telefone, nif, morada));
        System.out.println("Cliente adicionado.");
        gravar();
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
        gravar();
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
        if (aparelho.equals("") || !nomeValido(nomeCliente)) {
            System.out.println("Aparelho vazio ou nome de cliente inválido.");
            return;
        }
        reparacoes.add(new Reparacao(aparelho, nomeCliente));
        System.out.println("Reparação adicionada, estado recebida.");
        gravar();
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
        System.out.println("Estados:");
        for (int i = 0; i < Reparacao.ESTADOS.length; i++) {
            System.out.println((i + 1) + ". " + Reparacao.ESTADOS[i]);
        }
        int escolha = lerInteiro("Novo estado: ");
        if (escolha < 1 || escolha > Reparacao.ESTADOS.length) {
            System.out.println("Esse estado não existe.");
            return;
        }
        reparacoes.get(numero - 1).setEstado(Reparacao.ESTADOS[escolha - 1]);
        System.out.println(reparacoes.get(numero - 1));
        gravar();
    }

    // MENU: na mesma peca da para baixar stock ou mudar o preco
    private static void stockEPreco() {
        listarPecas();
        if (pecas.isEmpty()) {
            return;
        }
        int numero = lerInteiro("Número da peça: ");
        if (numero < 1 || numero > pecas.size()) {
            System.out.println("Esse número não existe.");
            return;
        }
        Peca peca = pecas.get(numero - 1);
        System.out.println(peca);
        System.out.println("1. Baixar stock");
        System.out.println("2. Mudar preço");
        int opcao = lerInteiro("Opção: ");
        if (opcao == 1) {
            int qtd = lerInteiro("Quantidade a baixar: ");
            if (qtd <= 0) {
                System.out.println("A quantidade tem de ser maior que zero.");
                return;
            }
            if (!peca.baixar(qtd)) {
                System.out.println("Não pode ficar negativo. Stock atual: " + peca.getQuantidade() + ".");
                return;
            }
            System.out.println(peca);
            gravar();
        } else if (opcao == 2) {
            double preco = lerDouble("Novo preço: ");
            if (!peca.setPreco(preco)) {
                System.out.println("O preço tem de ser maior que zero.");
                return;
            }
            System.out.println(peca);
            gravar();
        } else {
            System.out.println("Opção desconhecida.");
        }
    }

    // GRAVAR: as tres listas, cada uma no seu ficheiro
    private static void gravar() {
        new File("dados").mkdir();
        gravarUm(FICHEIRO_CLIENTES, clientes);
        gravarUm(FICHEIRO_PECAS, pecas);
        gravarUm(FICHEIRO_REPARACOES, reparacoes);
    }

    private static void gravarUm(String caminho, Object lista) {
        try {
            ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(caminho));
            out.writeObject(lista);
            out.close();
        } catch (IOException e) {
            System.out.println("Não consegui gravar " + caminho + ".");
        }
    }

    private static void carregar() {
        clientes = lerLista(FICHEIRO_CLIENTES);
        pecas = lerLista(FICHEIRO_PECAS);
        reparacoes = lerLista(FICHEIRO_REPARACOES);
    }

    @SuppressWarnings("unchecked")
    private static <T> ArrayList<T> lerLista(String caminho) {
        ArrayList<T> lista = new ArrayList<T>();
        File f = new File(caminho);
        if (!f.exists()) {
            return lista;
        }
        try {
            ObjectInputStream in = new ObjectInputStream(new FileInputStream(f));
            lista = (ArrayList<T>) in.readObject();
            in.close();
        } catch (IOException e) {
            System.out.println("Não consegui ler " + caminho + ".");
        } catch (ClassNotFoundException e) {
            System.out.println("Ficheiro incompatível: " + caminho + ".");
        }
        return lista;
    }

    private static boolean nomeValido(String nome) {
        if (nome.equals("")) {
            return false;
        }
        boolean temLetra = false;
        for (int i = 0; i < nome.length(); i++) {
            char c = nome.charAt(i);
            if (Character.isLetter(c)) {
                temLetra = true;
            } else if (c != ' ' && c != '-') {
                return false;
            }
        }
        return temLetra;
    }

    private static boolean digitosCertos(String texto, int tamanho) {
        if (texto.length() != tamanho) {
            return false;
        }
        for (int i = 0; i < texto.length(); i++) {
            if (!Character.isDigit(texto.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    // so numeros, 9 digitos. se falhar, a pergunta abre outra vez
    private static long lerTelemovel() {
        while (true) {
            String texto = lerTexto("Telemóvel: ");
            if (digitosCertos(texto, 9) && texto.charAt(0) != '0') {
                return Long.parseLong(texto);
            }
            System.out.println("O telemóvel só pode ter 9 números. Tenta outra vez.");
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
