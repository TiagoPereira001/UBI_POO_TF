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
// MENU: clientes, pecas, reparacoes, tecnicos, pedidos e a janela.
// GRAVAR: dados/clientes.dat, dados/pecas.dat, dados/reparacoes.dat,
//         dados/tecnicos.dat, dados/pedidos.dat

/**
 * Menu da oficina Repara Santos.
 * <p>
 * Lê as cinco listas ao arrancar e grava quando uma alteração é aceite.
 * A opção 9 abre a {@link Janela}. O {@code 0} no menu fecha o programa.
 * Dentro de uma opção, {@code 0} volta ao menu.
 *
 * @author Tiago Bolota
 * @author Tiago Pereira
 * @version 2.0
 * @since 2026-11-23
 */
public class Main {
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

    /** Clientes gravados em {@code dados/clientes.dat}. A janela usa a mesma lista. */
    static ArrayList<Cliente> clientes = new ArrayList<Cliente>();
    /** Peças gravadas em {@code dados/pecas.dat}. */
    static ArrayList<Peca> pecas = new ArrayList<Peca>();
    /** Reparações gravadas em {@code dados/reparacoes.dat}. */
    static ArrayList<Reparacao> reparacoes = new ArrayList<Reparacao>();
    /** Técnicos gravados em {@code dados/tecnicos.dat}. */
    static ArrayList<Tecnico> tecnicos = new ArrayList<Tecnico>();
    /** Pedidos gravados em {@code dados/pedidos.dat}. */
    static ArrayList<PedidoPeca> pedidos = new ArrayList<PedidoPeca>();
    /** Leitor do teclado. Não é fechado, para o menu poder continuar. */
    private static Scanner scanner = new Scanner(System.in);

    /**
     * Esta classe só tem métodos estáticos.
     */
    private Main() {
    }

    /**
     * Arranca o menu.
     *
     * @param args não são usados
     */
    public static void main(String[] args) {
        carregar();
        boolean sair = false;
        while (!sair) {
            System.out.println();
            System.out.println("Repara Santos");
            System.out.println("1. Adicionar cliente");
            System.out.println("2. Listar clientes");
            System.out.println("3. Adicionar peça");
            System.out.println("4. Listar peças");
            System.out.println("5. Adicionar reparação");
            System.out.println("6. Listar reparações");
            System.out.println("7. Mudar estado de uma reparação");
            System.out.println("8. Stock e preço de uma peça");
            System.out.println("9. Abrir janela");
            System.out.println("10. Adicionar técnico");
            System.out.println("11. Listar técnicos");
            System.out.println("12. Gerir uma reparação");
            System.out.println("13. Consultar reparações por telemóvel");
            System.out.println("14. Pedidos a fornecedores");
            System.out.println("0. Sair");
            int opcao = lerOpcaoMenu();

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
            } else if (opcao == 9) {
                Janela.abrir();
                System.out.println("A janela abriu. O menu continua.");
            } else if (opcao == 10) {
                adicionarTecnico();
            } else if (opcao == 11) {
                listarTecnicos();
            } else if (opcao == 12) {
                gerirReparacao();
            } else if (opcao == 13) {
                consultarPorTelemovel();
            } else if (opcao == 14) {
                pedidosFornecedores();
            } else if (opcao == 0) {
                gravar();
                sair = true;
                System.out.println("Até à próxima.");
            } else {
                outraVez("Opção desconhecida.");
            }
        }
        System.exit(0);
    }

    /**
     * Escreve uma pessoa. A ligação dinâmica chama o {@code toString} real.
     *
     * @param p pessoa a mostrar
     */
    static void mostrar(Pessoa p) {
        System.out.println(p);
    }

    /** Pede os dados do cliente. O 0 volta ao menu sem gravar. */
    private static void adicionarCliente() {
        System.out.println("0. Sair");
        String nome = lerNome("Nome: ");
        if (nome == null) {
            return;
        }
        Long telefone = lerTelemovel();
        if (telefone == null) {
            return;
        }
        String nif = lerNif();
        if (nif == null) {
            return;
        }
        String morada = lerObrigatorio("Morada: ", "A morada não pode ficar vazia.");
        if (morada == null) {
            return;
        }
        clientes.add(new Cliente(nome, telefone, nif, morada));
        System.out.println("Cliente adicionado.");
        gravar();
    }

    /** Escreve os clientes, com o número do ecrã. */
    private static void listarClientes() {
        if (clientes.isEmpty()) {
            System.out.println("Ainda não há clientes.");
            return;
        }
        for (int i = 0; i < clientes.size(); i++) {
            System.out.print((i + 1) + ". ");
            mostrar(clientes.get(i));
        }
    }

    /** Pede os dados da peça. O 0 volta ao menu sem gravar. */
    private static void adicionarPeca() {
        System.out.println("0. Sair");
        String nome = lerObrigatorio("Nome da peça: ", "O nome não pode ficar vazio.");
        if (nome == null) {
            return;
        }
        Double preco = lerPreco("Preço: ");
        if (preco == null) {
            return;
        }
        Integer quantidade = lerStock("Stock: ");
        if (quantidade == null) {
            return;
        }
        pecas.add(new Peca(nome, preco, quantidade));
        System.out.println("Peça adicionada.");
        gravar();
    }

    /** Escreve as peças, com o número do ecrã. */
    private static void listarPecas() {
        if (pecas.isEmpty()) {
            System.out.println("Ainda não há peças.");
            return;
        }
        for (int i = 0; i < pecas.size(); i++) {
            System.out.println((i + 1) + ". " + pecas.get(i));
        }
    }

    /** Pede aparelho, tipo, nome e data limite. O 0 volta ao menu sem gravar. */
    private static void adicionarReparacao() {
        System.out.println("0. Sair");
        String aparelho = lerObrigatorio("Aparelho e avaria: ", "O aparelho não pode ficar vazio.");
        if (aparelho == null) {
            return;
        }
        String tipo = lerObrigatorio("Tipo de aparelho: ", "O tipo não pode ficar vazio.");
        if (tipo == null) {
            return;
        }
        String nomeCliente = lerNomeClienteLista();
        if (nomeCliente == null) {
            return;
        }
        String dataLimite = lerDataLimite();
        if (dataLimite == null) {
            return;
        }
        reparacoes.add(new Reparacao(aparelho, tipo, nomeCliente, dataLimite));
        System.out.println("Reparação adicionada, estado recebida, data limite " + dataLimite + ".");
        gravar();
    }

    /** Escreve as reparações, com o número do ecrã. */
    private static void listarReparacoes() {
        if (reparacoes.isEmpty()) {
            System.out.println("Ainda não há reparações.");
            return;
        }
        for (int i = 0; i < reparacoes.size(); i++) {
            System.out.println((i + 1) + ". " + reparacoes.get(i));
        }
    }

    /** Mostra os estados e muda o da reparação escolhida. */
    private static void mudarEstado() {
        listarReparacoes();
        if (reparacoes.isEmpty()) {
            return;
        }
        System.out.println("0. Sair");
        Integer numero = lerIndice("Número da reparação: ", reparacoes.size(), "Esse número não existe.");
        if (numero == null) {
            return;
        }
        System.out.println("Estados:");
        for (int i = 0; i < Reparacao.ESTADOS.length; i++) {
            System.out.println((i + 1) + ". " + Reparacao.ESTADOS[i]);
        }
        System.out.println("0. Sair");
        Integer escolha = lerIndice("Novo estado: ", Reparacao.ESTADOS.length, "Esse estado não existe.");
        if (escolha == null) {
            return;
        }
        reparacoes.get(numero - 1).setEstado(Reparacao.ESTADOS[escolha - 1]);
        System.out.println(reparacoes.get(numero - 1));
        gravar();
    }

    // MENU: na mesma peca da para baixar stock, aumentar stock ou mudar o preco
    /** Na peça escolhida, baixa stock, aumenta stock ou muda o preço. */
    private static void stockEPreco() {
        listarPecas();
        if (pecas.isEmpty()) {
            return;
        }
        System.out.println("0. Sair");
        Integer numero = lerIndice("Número da peça: ", pecas.size(), "Esse número não existe.");
        if (numero == null) {
            return;
        }
        Peca peca = pecas.get(numero - 1);
        System.out.println(peca);
        System.out.println("1. Baixar stock");
        System.out.println("2. Aumentar stock");
        System.out.println("3. Mudar preço");
        System.out.println("0. Sair");
        while (true) {
            Integer opcao = lerInteiro("Opção: ");
            if (opcao == null) {
                return;
            }
            if (opcao == 1) {
                while (true) {
                    Integer qtd = lerInteiro("Quantidade a baixar: ");
                    if (qtd == null) {
                        return;
                    }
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
                    Integer qtd = lerInteiro("Quantidade a aumentar: ");
                    if (qtd == null) {
                        return;
                    }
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
                Double preco = lerPreco("Novo preço: ");
                if (preco == null) {
                    return;
                }
                peca.setPreco(preco);
                System.out.println(peca);
                gravar();
                return;
            }
            outraVez("Opção desconhecida.");
        }
    }

    /** Pede os dados do técnico. O 0 volta ao menu sem gravar. */
    private static void adicionarTecnico() {
        System.out.println("0. Sair");
        String nome = lerNome("Nome: ");
        if (nome == null) {
            return;
        }
        Long telefone = lerTelemovel();
        if (telefone == null) {
            return;
        }
        String especialidade = lerObrigatorio("Especialidade: ", "A especialidade não pode ficar vazia.");
        if (especialidade == null) {
            return;
        }
        Double precoHora = lerPreco("Preço por hora: ");
        if (precoHora == null) {
            return;
        }
        tecnicos.add(new Tecnico(nome, telefone, especialidade, precoHora));
        System.out.println("Técnico adicionado.");
        gravar();
    }

    /** Escreve os técnicos, com o número do ecrã. */
    private static void listarTecnicos() {
        if (tecnicos.isEmpty()) {
            System.out.println("Ainda não há técnicos.");
            return;
        }
        for (int i = 0; i < tecnicos.size(); i++) {
            System.out.print((i + 1) + ". ");
            mostrar(tecnicos.get(i));
        }
    }

    // MENU: orcamento, autorizar, recusar, tecnico, peca, horas e custo
    /** Na reparação escolhida, trata orçamento, autorização, técnico, peças e horas. */
    private static void gerirReparacao() {
        listarReparacoes();
        if (reparacoes.isEmpty()) {
            return;
        }
        System.out.println("0. Sair");
        Integer numero = lerIndice("Número da reparação: ", reparacoes.size(), "Esse número não existe.");
        if (numero == null) {
            return;
        }
        Reparacao r = reparacoes.get(numero - 1);
        System.out.println(r);
        System.out.println("1. Definir orçamento");
        System.out.println("2. Autorizar");
        System.out.println("3. Recusar");
        System.out.println("4. Atribuir técnico");
        System.out.println("5. Usar peça");
        System.out.println("6. Registar horas");
        System.out.println("7. Ver custo");
        System.out.println("0. Sair");
        while (true) {
            Integer opcao = lerInteiro("Opção: ");
            if (opcao == null) {
                return;
            }
            if (opcao == 1) {
                Double valor = lerPreco("Orçamento: ");
                if (valor == null) {
                    return;
                }
                if (!r.definirOrcamento(valor)) {
                    outraVez("O orçamento tem de ser maior que zero.");
                    continue;
                }
                System.out.println(r);
                gravar();
                return;
            }
            if (opcao == 2) {
                while (true) {
                    Integer dias = lerInteiro("Dias previstos: ");
                    if (dias == null) {
                        return;
                    }
                    if (r.autorizar(dias)) {
                        System.out.println(r);
                        gravar();
                        return;
                    }
                    if (r.getOrcamento() <= 0) {
                        outraVez("Ainda não há orçamento.");
                    } else {
                        outraVez("Os dias previstos têm de ser maiores que zero.");
                    }
                }
            }
            if (opcao == 3) {
                r.recusar();
                System.out.println(r);
                gravar();
                return;
            }
            if (opcao == 4) {
                listarTecnicos();
                if (tecnicos.isEmpty()) {
                    return;
                }
                System.out.println("0. Sair");
                Integer numTec = lerIndice("Número do técnico: ", tecnicos.size(), "Esse número não existe.");
                if (numTec == null) {
                    return;
                }
                r.atribuirTecnico(tecnicos.get(numTec - 1));
                System.out.println(r);
                gravar();
                return;
            }
            if (opcao == 5) {
                listarPecas();
                if (pecas.isEmpty()) {
                    return;
                }
                System.out.println("0. Sair");
                Integer numPeca = lerIndice("Número da peça: ", pecas.size(), "Esse número não existe.");
                if (numPeca == null) {
                    return;
                }
                Peca peca = pecas.get(numPeca - 1);
                while (true) {
                    Integer qtd = lerInteiro("Quantidade: ");
                    if (qtd == null) {
                        return;
                    }
                    if (qtd <= 0) {
                        outraVez("A quantidade tem de ser maior que zero.");
                        continue;
                    }
                    if (!r.usarPeca(peca, qtd)) {
                        outraVez("Não pode ficar negativo. Stock atual: " + peca.getQuantidade() + ".");
                        continue;
                    }
                    break;
                }
                System.out.println(r);
                gravar();
                return;
            }
            if (opcao == 6) {
                while (true) {
                    Double h = lerDouble("Horas: ");
                    if (h == null) {
                        return;
                    }
                    if (r.adicionarHoras(h)) {
                        System.out.println(r);
                        gravar();
                        return;
                    }
                    outraVez("As horas têm de ser maiores que zero.");
                }
            }
            if (opcao == 7) {
                System.out.println("Custo: " + r.custoEmEuros());
                return;
            }
            outraVez("Opção desconhecida.");
        }
    }

    /** Procura o cliente pelo telemóvel e lista as reparações dele. */
    private static void consultarPorTelemovel() {
        System.out.println("0. Sair");
        Long telefone = lerTelemovel();
        if (telefone == null) {
            return;
        }
        Cliente cliente = null;
        for (int i = 0; i < clientes.size(); i++) {
            if (clientes.get(i).getTelefone() == telefone) {
                cliente = clientes.get(i);
                break;
            }
        }
        if (cliente == null) {
            System.out.println("Não há cliente com esse telemóvel.");
            return;
        }
        mostrar(cliente);
        boolean alguma = false;
        for (int i = 0; i < reparacoes.size(); i++) {
            if (reparacoes.get(i).getNomeCliente().equals(cliente.getNome())) {
                System.out.println((i + 1) + ". " + reparacoes.get(i));
                alguma = true;
            }
        }
        if (!alguma) {
            System.out.println("Esse cliente ainda não tem reparações.");
        }
    }

    // MENU: novo pedido, listar e receber
    /** Pedidos a fornecedores: criar, listar ou receber. */
    private static void pedidosFornecedores() {
        System.out.println("1. Novo pedido");
        System.out.println("2. Listar pedidos");
        System.out.println("3. Receber pedido");
        System.out.println("0. Sair");
        while (true) {
            Integer opcao = lerInteiro("Opção: ");
            if (opcao == null) {
                return;
            }
            if (opcao == 1) {
                novoPedido();
                return;
            }
            if (opcao == 2) {
                listarPedidos();
                return;
            }
            if (opcao == 3) {
                receberPedido();
                return;
            }
            outraVez("Opção desconhecida.");
        }
    }

    /** Pede os dados do pedido. O 0 volta ao menu sem gravar. */
    private static void novoPedido() {
        System.out.println("0. Sair");
        String nome = lerObrigatorio("Nome da peça: ", "O nome não pode ficar vazio.");
        if (nome == null) {
            return;
        }
        Integer quantidade = lerStock("Quantidade: ");
        if (quantidade == null) {
            return;
        }
        String fornecedor = lerObrigatorio("Fornecedor: ", "O fornecedor não pode ficar vazio.");
        if (fornecedor == null) {
            return;
        }
        Double preco = lerPreco("Preço unitário: ");
        if (preco == null) {
            return;
        }
        pedidos.add(new PedidoPeca(nome, quantidade, fornecedor, preco));
        System.out.println("Pedido adicionado.");
        gravar();
    }

    /** Escreve os pedidos, com o número do ecrã. */
    private static void listarPedidos() {
        if (pedidos.isEmpty()) {
            System.out.println("Ainda não há pedidos.");
            return;
        }
        for (int i = 0; i < pedidos.size(); i++) {
            System.out.println((i + 1) + ". " + pedidos.get(i));
        }
    }

    /** Recebe o pedido escolhido e aumenta o stock da peça escolhida. */
    private static void receberPedido() {
        listarPedidos();
        if (pedidos.isEmpty()) {
            return;
        }
        System.out.println("0. Sair");
        Integer numPed = lerIndice("Número do pedido: ", pedidos.size(), "Esse número não existe.");
        if (numPed == null) {
            return;
        }
        PedidoPeca pedido = pedidos.get(numPed - 1);
        if (pedido.isRecebido()) {
            System.out.println("Esse pedido já foi recebido.");
            return;
        }
        listarPecas();
        if (pecas.isEmpty()) {
            return;
        }
        System.out.println("0. Sair");
        Integer numPeca = lerIndice("Número da peça a aumentar: ", pecas.size(), "Esse número não existe.");
        if (numPeca == null) {
            return;
        }
        Peca peca = pecas.get(numPeca - 1);
        if (!pedido.receber(peca)) {
            outraVez("Não consegui receber o pedido.");
            return;
        }
        System.out.println(pedido);
        System.out.println(peca);
        gravar();
    }

    // GRAVAR: as cinco listas, cada uma no seu ficheiro
    /** Grava as cinco listas, cada uma no seu ficheiro. */
    static void gravar() {
        new File("dados").mkdir();
        gravarUm(FICHEIRO_CLIENTES, clientes);
        gravarUm(FICHEIRO_PECAS, pecas);
        gravarUm(FICHEIRO_REPARACOES, reparacoes);
        gravarUm(FICHEIRO_TECNICOS, tecnicos);
        gravarUm(FICHEIRO_PEDIDOS, pedidos);
    }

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
    static void carregar() {
        clientes = lerLista(FICHEIRO_CLIENTES);
        pecas = lerLista(FICHEIRO_PECAS);
        reparacoes = lerLista(FICHEIRO_REPARACOES);
        tecnicos = lerLista(FICHEIRO_TECNICOS);
        pedidos = lerLista(FICHEIRO_PEDIDOS);
    }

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

    /**
     * Diz se o nome só tem letras, espaços e hífen, e pelo menos uma letra.
     *
     * @param nome texto a ver
     * @return {@code true} se só tiver letras, espaços e hífen, e pelo menos uma letra
     */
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

    /**
     * Diz o erro do nome, ou {@code null} se servir.
     *
     * @param nome texto do nome
     * @return a frase do erro, ou {@code null} se o nome servir
     */
    static String erroNome(String nome) {
        if (nomeValido(nome)) {
            return null;
        }
        return "O nome só pode ter letras, espaços e hífen.";
    }

    /**
     * Diz o erro do telemóvel, ou {@code null} se servir.
     *
     * @param texto o que foi escrito
     * @return a frase do erro, ou {@code null} se forem 9 dígitos sem zero à esquerda
     */
    static String erroTelemovel(String texto) {
        if (texto != null && digitosCertos(texto, 9) && texto.charAt(0) != '0') {
            return null;
        }
        return "O telemóvel só pode ter 9 números.";
    }

    /**
     * Diz o erro do NIF, ou {@code null} se servir.
     *
     * @param texto o que foi escrito
     * @return a frase do erro, ou {@code null} se forem 9 dígitos
     */
    static String erroNif(String texto) {
        if (texto != null && digitosCertos(texto, 9)) {
            return null;
        }
        return "O NIF tem de ter 9 dígitos.";
    }

    /**
     * Diz o erro se o texto estiver vazio.
     *
     * @param texto o que foi escrito
     * @param motivo frase se estiver vazio
     * @return {@code motivo}, ou {@code null} se houver texto
     */
    static String erroVazio(String texto, String motivo) {
        if (texto != null && !texto.equals("")) {
            return null;
        }
        return motivo;
    }

    /**
     * Diz o erro do preço, ou {@code null} se servir.
     *
     * @param texto preço, com ponto ou vírgula
     * @return a frase do erro, ou {@code null} se for maior que zero
     */
    static String erroPreco(String texto) {
        try {
            if (numeroDecimal(texto) > 0) {
                return null;
            }
        } catch (NumberFormatException e) {
            return "Tem de ser um número.";
        }
        return "O preço tem de ser maior que zero.";
    }

    /**
     * Converte o texto do preço para número.
     *
     * @param texto preço já aceite por {@link #erroPreco(String)}
     * @return o número
     */
    static double numeroDecimal(String texto) {
        return Double.parseDouble(texto.trim().replace(',', '.'));
    }

    /**
     * Diz o erro da quantidade, ou {@code null} se servir.
     *
     * @param texto um inteiro
     * @param motivo frase se não for maior que zero
     * @return a frase do erro, ou {@code null} se for maior que zero
     */
    static String erroQuantidade(String texto, String motivo) {
        try {
            if (Integer.parseInt(texto.trim()) > 0) {
                return null;
            }
        } catch (NumberFormatException e) {
            return "Tem de ser um número inteiro.";
        } catch (NullPointerException e) {
            return "Tem de ser um número inteiro.";
        }
        return motivo;
    }

    /**
     * Diz o erro se o nome não estiver na lista de clientes.
     *
     * @param nome nome a procurar
     * @return a frase do erro, ou {@code null} se o cliente existir
     */
    static String erroClienteLista(String nome) {
        for (int i = 0; i < clientes.size(); i++) {
            if (clientes.get(i).getNome().equals(nome)) {
                return null;
            }
        }
        return "Esse cliente não está na lista.";
    }

    /**
     * Diz o erro da data, ou {@code null} se servir.
     *
     * @param texto data em dia-mês-ano
     * @return a frase do erro, ou {@code null} se for hoje ou depois
     */
    static String erroData(String texto) {
        if (texto == null || !texto.matches("\\d{2}-\\d{2}-\\d{4}")) {
            return "A data limite é dd-mm-aaaa.";
        }
        try {
            DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd-MM-uuuu")
                .withResolverStyle(ResolverStyle.STRICT);
            LocalDate data = LocalDate.parse(texto, formato);
            if (data.isBefore(LocalDate.now())) {
                return "A data limite já passou.";
            }
            return null;
        } catch (DateTimeParseException e) {
            return "A data limite é dd-mm-aaaa.";
        }
    }

    /**
     * Diz se o texto tem só dígitos e o tamanho certo.
     *
     * @param texto texto a ver
     * @param tamanho número de dígitos exigido
     * @return {@code true} se forem só dígitos e o tamanho bater certo
     */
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
    /**
     * Escreve o motivo e pede outra vez.
     *
     * @param motivo o que correu mal
     */
    private static void outraVez(String motivo) {
        System.out.println(motivo + " Tenta outra vez.");
    }

    /**
     * Pede um nome válido.
     *
     * @param prompt pergunta no ecrã
     * @return o nome, ou {@code null} se for 0
     */
    private static String lerNome(String prompt) {
        while (true) {
            String nome = lerLinha(prompt);
            if (nome == null) {
                return null;
            }
            if (nomeValido(nome)) {
                return nome;
            }
            outraVez("O nome só pode ter letras, espaços e hífen.");
        }
    }

    /**
     * Pede o nome de um cliente que já esteja na lista.
     *
     * @return o nome, ou {@code null} se for 0
     */
    private static String lerNomeClienteLista() {
        while (true) {
            String nome = lerNome("Nome do cliente: ");
            if (nome == null) {
                return null;
            }
            String erro = erroClienteLista(nome);
            if (erro == null) {
                return nome;
            }
            outraVez(erro);
        }
    }

    /**
     * Pede o NIF.
     *
     * @return o NIF de 9 dígitos, ou {@code null} se for 0
     */
    private static String lerNif() {
        while (true) {
            String nif = lerLinha("NIF: ");
            if (nif == null) {
                return null;
            }
            if (digitosCertos(nif, 9)) {
                return nif;
            }
            outraVez("O NIF tem de ter 9 dígitos.");
        }
    }

    /**
     * Pede um texto que não pode ficar vazio.
     *
     * @param prompt pergunta no ecrã
     * @param motivo frase se o texto vier vazio
     * @return o texto, ou {@code null} se for 0
     */
    private static String lerObrigatorio(String prompt, String motivo) {
        while (true) {
            String texto = lerLinha(prompt);
            if (texto == null) {
                return null;
            }
            if (!texto.equals("")) {
                return texto;
            }
            outraVez(motivo);
        }
    }

    /**
     * Pede um preço maior que zero.
     *
     * @param prompt pergunta no ecrã
     * @return o preço maior que zero, ou {@code null} se for 0
     */
    private static Double lerPreco(String prompt) {
        while (true) {
            Double preco = lerDouble(prompt);
            if (preco == null) {
                return null;
            }
            if (preco > 0) {
                return preco;
            }
            outraVez("O preço tem de ser maior que zero.");
        }
    }

    /**
     * Pede um stock maior que zero.
     *
     * @param prompt pergunta no ecrã
     * @return o stock maior que zero, ou {@code null} se for 0
     */
    private static Integer lerStock(String prompt) {
        while (true) {
            Integer qtd = lerInteiro(prompt);
            if (qtd == null) {
                return null;
            }
            if (qtd > 0) {
                return qtd;
            }
            outraVez("O stock tem de ser maior que zero.");
        }
    }

    /**
     * Pede um número de lista entre 1 e o tamanho.
     *
     * @param prompt pergunta no ecrã
     * @param tamanho tamanho da lista
     * @param motivo frase se o número não existir
     * @return a posição a começar em 1, ou {@code null} se for 0
     */
    private static Integer lerIndice(String prompt, int tamanho, String motivo) {
        while (true) {
            Integer numero = lerInteiro(prompt);
            if (numero == null) {
                return null;
            }
            if (numero >= 1 && numero <= tamanho) {
                return numero;
            }
            outraVez(motivo);
        }
    }

    /**
     * Pergunta a data limite outra vez até servir, ou até o 0.
     *
     * @return a data limite, ou {@code null} se for 0
     */
    private static String lerDataLimite() {
        while (true) {
            String texto = lerLinha("Precisa até quando? (data limite, dd-mm-aaaa): ");
            if (texto == null) {
                return null;
            }
            String erro = erroData(texto);
            if (erro == null) {
                return texto;
            }
            outraVez(erro);
        }
    }

    // so numeros, 9 digitos. se falhar, a pergunta abre outra vez
    /**
     * Pede o telemóvel.
     *
     * @return o telemóvel, ou {@code null} se for 0
     */
    private static Long lerTelemovel() {
        while (true) {
            String texto = lerLinha("Telemóvel: ");
            if (texto == null) {
                return null;
            }
            String erro = erroTelemovel(texto);
            if (erro == null) {
                return Long.parseLong(texto);
            }
            outraVez(erro);
        }
    }

    /**
     * Lê uma linha do teclado.
     *
     * @param prompt pergunta no ecrã
     * @return a linha, sem espaços nas pontas
     */
    private static String lerTexto(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    // 0 ou sair: volta ao menu e nao grava o que ficou a meio
    /**
     * Lê uma linha; 0 ou sair voltam ao menu.
     *
     * @param prompt pergunta no ecrã
     * @return o texto, ou {@code null} se a pessoa escrever 0 ou sair
     */
    private static String lerLinha(String prompt) {
        String texto = lerTexto(prompt);
        if (texto.equals("0") || texto.equalsIgnoreCase("sair")) {
            System.out.println("Voltaste ao menu.");
            return null;
        }
        return texto;
    }

    /**
     * Lê a opção do menu principal.
     *
     * @return a opção do menu principal. 0 e sair fecham o programa
     */
    private static int lerOpcaoMenu() {
        while (true) {
            String texto = lerTexto("Opção: ");
            if (texto.equals("0") || texto.equalsIgnoreCase("sair")) {
                return 0;
            }
            try {
                return Integer.parseInt(texto);
            } catch (NumberFormatException e) {
                outraVez("Tem de ser um número inteiro.");
            }
        }
    }

    /**
     * Pede um número inteiro.
     *
     * @param prompt pergunta no ecrã
     * @return o inteiro, ou {@code null} se for 0
     */
    private static Integer lerInteiro(String prompt) {
        while (true) {
            String texto = lerLinha(prompt);
            if (texto == null) {
                return null;
            }
            try {
                return Integer.parseInt(texto);
            } catch (NumberFormatException e) {
                outraVez("Tem de ser um número inteiro.");
            }
        }
    }

    /**
     * Pede um número com casas decimais.
     *
     * @param prompt pergunta no ecrã
     * @return o número, ou {@code null} se for 0
     */
    private static Double lerDouble(String prompt) {
        while (true) {
            String texto = lerLinha(prompt);
            if (texto == null) {
                return null;
            }
            texto = texto.replace(',', '.');
            try {
                return Double.parseDouble(texto);
            } catch (NumberFormatException e) {
                outraVez("Tem de ser um número.");
            }
        }
    }
}
