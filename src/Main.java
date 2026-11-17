import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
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
                outraVez("Opção desconhecida.");
            }
        }
    }

    private static void adicionarCliente() {
        String nome = lerNome("Nome: ");
        long telefone = lerTelemovel();
        String nif = lerNif();
        String morada = lerObrigatorio("Morada: ", "A morada não pode ficar vazia.");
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
        String nome = lerObrigatorio("Nome da peça: ", "O nome não pode ficar vazio.");
        double preco = lerPreco("Preço: ");
        int quantidade = lerStock("Stock: ");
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
        String aparelho = lerObrigatorio("Aparelho e avaria: ", "O aparelho não pode ficar vazio.");
        String nomeCliente = lerNome("Nome do cliente: ");
        String dataLimite = lerDataLimite();
        reparacoes.add(new Reparacao(aparelho, nomeCliente, dataLimite));
        System.out.println("Reparação adicionada, estado recebida, data limite " + dataLimite + ".");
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
        int numero = lerIndice("Número da reparação: ", reparacoes.size(), "Esse número não existe.");
        System.out.println("Estados:");
        for (int i = 0; i < Reparacao.ESTADOS.length; i++) {
            System.out.println((i + 1) + ". " + Reparacao.ESTADOS[i]);
        }
        int escolha = lerIndice("Novo estado: ", Reparacao.ESTADOS.length, "Esse estado não existe.");
        reparacoes.get(numero - 1).setEstado(Reparacao.ESTADOS[escolha - 1]);
        System.out.println(reparacoes.get(numero - 1));
        gravar();
    }

    // MENU: na mesma peca da para baixar stock, aumentar stock ou mudar o preco
    private static void stockEPreco() {
        listarPecas();
        if (pecas.isEmpty()) {
            return;
        }
        int numero = lerIndice("Número da peça: ", pecas.size(), "Esse número não existe.");
        Peca peca = pecas.get(numero - 1);
        System.out.println(peca);
        System.out.println("1. Baixar stock");
        System.out.println("2. Aumentar stock");
        System.out.println("3. Mudar preço");
        while (true) {
            int opcao = lerInteiro("Opção: ");
            if (opcao == 1) {
                while (true) {
                    int qtd = lerInteiro("Quantidade a baixar: ");
                    if (qtd <= 0) {
                        outraVez("A quantidade tem de ser maior que zero.");
                        continue;
                    }
                    if (!peca.baixar(qtd)) {
                        outraVez("Não pode ficar negativo. Stock atual: " + peca.getQuantidade() + ".");
                        continue;
                    }
                    break;
                }
                System.out.println(peca);
                gravar();
                return;
            }
            if (opcao == 2) {
                while (true) {
                    int qtd = lerInteiro("Quantidade a aumentar: ");
                    if (peca.aumentar(qtd)) {
                        break;
                    }
                    outraVez("A quantidade tem de ser maior que zero.");
                }
                System.out.println(peca);
                gravar();
                return;
            }
            if (opcao == 3) {
                peca.setPreco(lerPreco("Novo preço: "));
                System.out.println(peca);
                gravar();
                return;
            }
            outraVez("Opção desconhecida.");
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

    // entrada errada: diz o motivo e abre a mesma pergunta
    private static void outraVez(String motivo) {
        System.out.println(motivo + " Tenta outra vez.");
    }

    private static String lerNome(String prompt) {
        while (true) {
            String nome = lerTexto(prompt);
            if (nomeValido(nome)) {
                return nome;
            }
            outraVez("O nome só pode ter letras, espaços e hífen.");
        }
    }

    private static String lerNif() {
        while (true) {
            String nif = lerTexto("NIF: ");
            if (digitosCertos(nif, 9)) {
                return nif;
            }
            outraVez("O NIF tem de ter 9 dígitos.");
        }
    }

    private static String lerObrigatorio(String prompt, String motivo) {
        while (true) {
            String texto = lerTexto(prompt);
            if (!texto.equals("")) {
                return texto;
            }
            outraVez(motivo);
        }
    }

    private static double lerPreco(String prompt) {
        while (true) {
            double preco = lerDouble(prompt);
            if (preco > 0) {
                return preco;
            }
            outraVez("O preço tem de ser maior que zero.");
        }
    }

    private static int lerStock(String prompt) {
        while (true) {
            int qtd = lerInteiro(prompt);
            if (qtd >= 0) {
                return qtd;
            }
            outraVez("O stock não pode ser negativo.");
        }
    }

    private static int lerIndice(String prompt, int tamanho, String motivo) {
        while (true) {
            int numero = lerInteiro(prompt);
            if (numero >= 1 && numero <= tamanho) {
                return numero;
            }
            outraVez(motivo);
        }
    }

    // dia-mes-ano, hoje ou depois. se falhar, a pergunta abre outra vez
    private static String lerDataLimite() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd-MM-uuuu").withResolverStyle(ResolverStyle.STRICT);
        while (true) {
            String texto = lerTexto("Precisa até quando? (data limite, dd-mm-aaaa): ");
            if (!texto.matches("\\d{2}-\\d{2}-\\d{4}")) {
                outraVez("A data limite é dd-mm-aaaa.");
                continue;
            }
            try {
                LocalDate data = LocalDate.parse(texto, formato);
                if (data.isBefore(LocalDate.now())) {
                    outraVez("A data limite já passou.");
                    continue;
                }
                return texto;
            } catch (DateTimeParseException e) {
                outraVez("A data limite é dd-mm-aaaa.");
            }
        }
    }

    // so numeros, 9 digitos. se falhar, a pergunta abre outra vez
    private static long lerTelemovel() {
        while (true) {
            String texto = lerTexto("Telemóvel: ");
            if (digitosCertos(texto, 9) && texto.charAt(0) != '0') {
                return Long.parseLong(texto);
            }
            outraVez("O telemóvel só pode ter 9 números.");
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
                outraVez("Tem de ser um número inteiro.");
            }
        }
    }

    private static double lerDouble(String prompt) {
        while (true) {
            String texto = lerTexto(prompt).replace(',', '.');
            try {
                return Double.parseDouble(texto);
            } catch (NumberFormatException e) {
                outraVez("Tem de ser um número.");
            }
        }
    }
}
