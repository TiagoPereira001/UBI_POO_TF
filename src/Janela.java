import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;

// FICHEIRO: Janela.java
// MENU: os separadores seguem a ordem do menu principal.
// POO: HERANCA (extends JFrame)

/**
 * Janela da oficina Repara Santos.
 * Organizamos as operações pelos mesmos grupos do menu: clientes,
 * reparações, técnicos, peças e fornecedores e estatísticas. Usamos as
 * listas e as verificações de {@link Main}. Fechar a janela não fecha o menu.
 *
 * @author Tiago Bolota
 * @author Tiago Pereira
 * @version 2.0
 * @since 2026-11-30
 * @see Main
 * @see Reparacao
 */
public class Janela extends JFrame {
    /** Versão da classe gravada em ficheiro. */
    private static final long serialVersionUID = 1L;

    /** Separadores da janela. */
    private final JTabbedPane separadores = new JTabbedPane();

    /** Lista visível no separador Clientes. */
    private final JTextArea listaClientes = criarLista();
    /** Lista visível no separador Reparações. */
    private final JTextArea listaReparacoes = criarLista();
    /** Lista visível no separador Técnicos. */
    private final JTextArea listaTecnicos = criarLista();
    /** Lista de peças em stock. */
    private final JTextArea listaPecas = criarLista();
    /** Lista de pedidos a fornecedores. */
    private final JTextArea listaPedidos = criarLista();
    /** Texto das estatísticas (§1 + tema 8). */
    private final JTextArea listaEstatisticas = criarLista();

    /** Nome do cliente a adicionar. */
    private final JTextField nomeCliente = new JTextField();
    /** Telemóvel do cliente a adicionar. */
    private final JTextField telefoneCliente = new JTextField();
    /** NIF do cliente a adicionar. */
    private final JTextField nifCliente = new JTextField();
    /** Morada do cliente a adicionar. */
    private final JTextField moradaCliente = new JTextField();
    /** Campo para consultar reparações pelo telemóvel. */
    private final JTextField telefoneConsulta = new JTextField();

    /** Aparelho e avaria a registar. */
    private final JTextField aparelho = new JTextField();
    /** Tipo do aparelho, escolhido da lista. */
    private final JComboBox<String> tipoAparelho = new JComboBox<String>(Reparacao.TIPOS);
    /** Cliente associado à reparação. */
    private final JComboBox<Cliente> clienteReparacao = new JComboBox<Cliente>();
    /** Data limite da reparação. */
    private final JTextField dataLimite = new JTextField();

    /** Nomes dos meses, para o topo do calendário. */
    private static final String[] MESES = {"janeiro", "fevereiro", "março", "abril", "maio", "junho",
        "julho", "agosto", "setembro", "outubro", "novembro", "dezembro"};
    /** Dias da semana, a começar à segunda. */
    private static final String[] DIAS_SEMANA = {"Seg", "Ter", "Qua", "Qui", "Sex", "Sáb", "Dom"};
    /** Janela do calendário aberta neste momento. */
    private JDialog calendario;
    /** Mês que o calendário está a mostrar. */
    private YearMonth mesCalendario;
    /** Mês e ano no topo do calendário. */
    private JLabel rotuloMes;
    /** Grelha com os dias do mês. */
    private JPanel grelhaDias;
    /** Número da reparação a gerir. */
    private final JTextField numeroReparacao = new JTextField(4);
    /** Orçamento proposto ao cliente. */
    private final JTextField orcamento = new JTextField();
    /** Dias do prazo previsto. Vazio conta como zero. */
    private final JTextField diasPrevistos = new JTextField();
    /** Horas do prazo previsto. Vazio conta como zero. */
    private final JTextField horasPrevistas = new JTextField();
    /** Minutos do prazo previsto. Vazio conta como zero. */
    private final JTextField minutosPrevistos = new JTextField();
    /** Quantidade de peças a usar. */
    private final JTextField quantidadePeca = new JTextField();
    /** Horas de mão de obra a registar. */
    private final JTextField horas = new JTextField();
    /** Técnico a atribuir à reparação. */
    private final JComboBox<Tecnico> tecnicoDaReparacao = new JComboBox<Tecnico>();
    /** Peça a usar na reparação. */
    private final JComboBox<Peca> pecaDaReparacao = new JComboBox<Peca>();
    /** Novo estado da reparação. */
    private final JComboBox<String> estadoReparacao = new JComboBox<String>(Reparacao.ESTADOS);

    /** Nome do técnico a adicionar. */
    private final JTextField nomeTecnico = new JTextField();
    /** Telemóvel do técnico a adicionar. */
    private final JTextField telefoneTecnico = new JTextField();
    /** Especialidade do técnico a adicionar. */
    private final JTextField especialidadeTecnico = new JTextField();
    /** Preço por hora do técnico a adicionar. */
    private final JTextField precoHoraTecnico = new JTextField();

    /** Peça cujo stock ou preço vai ser alterado. */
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
    /** Peça cujo stock aumenta ao receber o pedido. */
    private final JComboBox<Peca> pecaDoPedido = new JComboBox<Peca>();

    /** Monta a janela com cinco separadores pela ordem do menu. */
    public Janela() {
        super("Repara Santos");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        separadores.addTab("Clientes", painelClientes());
        separadores.addTab("Reparações", painelReparacoes());
        separadores.addTab("Técnicos", painelTecnicos());
        separadores.addTab("Peças e fornecedores", painelPecasEFornecedores());
        separadores.addTab("Estatísticas", painelEstatisticas());
        separadores.addChangeListener(e -> atualizarListas());
        setContentPane(separadores);
        setPreferredSize(new Dimension(1240, 690));
        pack();
        // mínimo mais baixo para caber em ecrãs pequenos; o layout redimensiona com a janela
        setMinimumSize(new Dimension(900, 560));
        setLocationRelativeTo(null);
        atualizarListas();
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

    /**
     * Monta o separador de clientes.
     *
     * @return painel de clientes
     */
    private JPanel painelClientes() {
        JPanel painel = painelBase();
        painel.add(new JScrollPane(listaClientes), BorderLayout.CENTER);
        JPanel formularios = new JPanel(new GridLayout(1, 2, 10, 0));

        JPanel cliente = painelSecao("Adicionar cliente");
        JPanel camposCliente = new JPanel(new GridLayout(4, 2, 6, 5));
        adicionarCampo(camposCliente, "Nome:", nomeCliente);
        adicionarCampo(camposCliente, "Telemóvel:", telefoneCliente);
        adicionarCampo(camposCliente, "NIF:", nifCliente);
        adicionarCampo(camposCliente, "Morada:", moradaCliente);
        cliente.add(camposCliente, BorderLayout.CENTER);
        cliente.add(botao("Adicionar cliente", e -> adicionarCliente()), BorderLayout.SOUTH);

        JPanel consulta = painelSecao("Consultar reparações por telemóvel");
        JPanel camposConsulta = new JPanel(new GridLayout(1, 2, 6, 5));
        adicionarCampo(camposConsulta, "Telemóvel:", telefoneConsulta);
        consulta.add(camposConsulta, BorderLayout.NORTH);
        consulta.add(botao("Consultar", e -> consultarPorTelemovel()), BorderLayout.SOUTH);

        formularios.add(cliente);
        formularios.add(consulta);
        painel.add(formularios, BorderLayout.SOUTH);
        return painel;
    }

    /**
     * Monta o separador para receber e gerir reparações.
     *
     * @return painel de reparações
     */
    private JPanel painelReparacoes() {
        JPanel receber = painelSecao("Receber aparelho");
        JPanel camposReceber = new JPanel(new GridLayout(2, 4, 6, 5));
        adicionarCampo(camposReceber, "Aparelho e avaria:", aparelho);
        adicionarCampo(camposReceber, "Tipo de aparelho:", tipoAparelho);
        adicionarCampo(camposReceber, "Cliente:", clienteReparacao);
        JPanel dataComCalendario = new JPanel(new BorderLayout(4, 0));
        dataComCalendario.add(dataLimite, BorderLayout.CENTER);
        dataComCalendario.add(botao("Calendário", e -> escolherData()), BorderLayout.EAST);
        adicionarCampo(camposReceber, "Data limite (dd-mm-aaaa):", dataComCalendario);
        receber.add(camposReceber, BorderLayout.NORTH);
        receber.add(botao("Receber aparelho", e -> receberAparelho()), BorderLayout.SOUTH);

        JPanel gerir = painelSecao("Gerir reparação");
        numeroReparacao.setColumns(4);
        orcamento.setColumns(8);
        diasPrevistos.setColumns(4);
        horasPrevistas.setColumns(4);
        minutosPrevistos.setColumns(4);
        quantidadePeca.setColumns(4);
        horas.setColumns(4);
        JPanel camposGerir = new JPanel(new GridLayout(8, 1, 0, 2));

        JPanel linha = novaLinha("N.º reparação:");
        linha.add(numeroReparacao);
        camposGerir.add(linha);

        linha = novaLinha("Orçamento (eur):");
        linha.add(orcamento);
        linha.add(botao("Definir orçamento", e -> definirOrcamento()));
        camposGerir.add(linha);

        linha = novaLinha("Prazo previsto:");
        linha.add(new JLabel("Dias"));
        linha.add(diasPrevistos);
        linha.add(new JLabel("Horas"));
        linha.add(horasPrevistas);
        linha.add(new JLabel("Minutos"));
        linha.add(minutosPrevistos);
        linha.add(botao("Autorizar", e -> autorizarReparacao()));
        linha.add(botao("Recusar", e -> recusarReparacao()));
        camposGerir.add(linha);

        linha = novaLinha("Técnico:");
        linha.add(tecnicoDaReparacao);
        linha.add(botao("Atribuir técnico", e -> atribuirTecnico()));
        camposGerir.add(linha);

        linha = novaLinha("Peça:");
        linha.add(pecaDaReparacao);
        linha.add(new JLabel("Quantidade:"));
        linha.add(quantidadePeca);
        linha.add(botao("Usar peça", e -> usarPeca()));
        camposGerir.add(linha);

        linha = novaLinha("Horas a somar:");
        linha.add(horas);
        linha.add(botao("Registar horas", e -> registarHoras()));
        camposGerir.add(linha);

        linha = novaLinha("Estado:");
        linha.add(estadoReparacao);
        linha.add(botao("Mudar estado", e -> mudarEstado()));
        camposGerir.add(linha);

        linha = novaLinha("Custo:");
        linha.add(botao("Ver custo", e -> mostrarCusto()));
        camposGerir.add(linha);
        gerir.add(camposGerir, BorderLayout.CENTER);

        JPanel formularios = new JPanel(new BorderLayout(0, 8));
        formularios.add(receber, BorderLayout.NORTH);
        formularios.add(gerir, BorderLayout.CENTER);
        JSplitPane divisao = new JSplitPane(
            JSplitPane.VERTICAL_SPLIT, new JScrollPane(listaReparacoes), formularios);
        divisao.setResizeWeight(0.35);
        divisao.setBorder(null);

        JPanel painel = painelBase();
        painel.add(divisao, BorderLayout.CENTER);
        return painel;
    }

    /**
     * Monta o separador dos técnicos.
     *
     * @return painel de técnicos
     */
    private JPanel painelTecnicos() {
        JPanel painel = painelBase();
        painel.add(new JScrollPane(listaTecnicos), BorderLayout.CENTER);
        JPanel formulario = painelSecao("Adicionar técnico");
        JPanel campos = new JPanel(new GridLayout(2, 4, 6, 5));
        adicionarCampo(campos, "Nome:", nomeTecnico);
        adicionarCampo(campos, "Telemóvel:", telefoneTecnico);
        adicionarCampo(campos, "Especialidade:", especialidadeTecnico);
        adicionarCampo(campos, "Preço por hora (eur):", precoHoraTecnico);
        formulario.add(campos, BorderLayout.CENTER);
        formulario.add(botao("Adicionar técnico", e -> adicionarTecnico()), BorderLayout.SOUTH);
        painel.add(formulario, BorderLayout.SOUTH);
        return painel;
    }

    /**
     * Monta o separador de peças, stock e fornecedores.
     *
     * @return painel de peças e fornecedores
     */
    private JPanel painelPecasEFornecedores() {
        JPanel listas = new JPanel(new GridLayout(1, 2, 10, 0));
        listas.add(painelComponente("Peças em stock", new JScrollPane(listaPecas)));
        listas.add(painelComponente("Pedidos a fornecedores", new JScrollPane(listaPedidos)));

        JPanel stock = painelSecao("Stock e preço de uma peça");
        JPanel camposStock = new JPanel(new GridLayout(3, 2, 6, 5));
        adicionarCampo(camposStock, "Peça:", pecaDeStock);
        adicionarCampo(camposStock, "Quantidade:", quantidadeStock);
        adicionarCampo(camposStock, "Novo preço (eur):", novoPreco);
        JPanel botoesStock = new JPanel(new GridLayout(3, 1, 0, 4));
        botoesStock.add(botao("Baixar stock", e -> mudarStock(true)));
        botoesStock.add(botao("Aumentar stock", e -> mudarStock(false)));
        botoesStock.add(botao("Mudar preço", e -> mudarPreco()));
        stock.add(camposStock, BorderLayout.NORTH);
        stock.add(botoesStock, BorderLayout.SOUTH);

        JPanel novaPeca = painelSecao("Adicionar peça");
        JPanel camposNovaPeca = new JPanel(new GridLayout(3, 2, 6, 5));
        adicionarCampo(camposNovaPeca, "Nome:", nomeNovaPeca);
        adicionarCampo(camposNovaPeca, "Preço (eur):", precoNovaPeca);
        adicionarCampo(camposNovaPeca, "Stock:", quantidadeNovaPeca);
        novaPeca.add(camposNovaPeca, BorderLayout.NORTH);
        novaPeca.add(botao("Adicionar peça", e -> adicionarPeca()), BorderLayout.SOUTH);

        JPanel pedido = painelSecao("Novo pedido");
        JPanel camposPedido = new JPanel(new GridLayout(4, 2, 6, 5));
        adicionarCampo(camposPedido, "Nome da peça:", nomePecaPedido);
        adicionarCampo(camposPedido, "Quantidade:", quantidadePedido);
        adicionarCampo(camposPedido, "Fornecedor:", fornecedorPedido);
        adicionarCampo(camposPedido, "Preço unitário (eur):", precoUnitarioPedido);
        pedido.add(camposPedido, BorderLayout.NORTH);
        pedido.add(botao("Adicionar pedido", e -> adicionarPedido()), BorderLayout.SOUTH);

        JPanel receber = painelSecao("Receber pedido");
        JPanel camposReceber = new JPanel(new GridLayout(2, 2, 6, 5));
        adicionarCampo(camposReceber, "N.º pedido:", numeroPedido);
        adicionarCampo(camposReceber, "Peça a aumentar:", pecaDoPedido);
        receber.add(camposReceber, BorderLayout.NORTH);
        receber.add(botao("Receber pedido", e -> receberPedido()), BorderLayout.SOUTH);

        JPanel gestaoPecas = new JPanel(new GridLayout(1, 4, 8, 0));
        gestaoPecas.add(stock);
        gestaoPecas.add(novaPeca);
        gestaoPecas.add(pedido);
        gestaoPecas.add(receber);

        JSplitPane divisao = new JSplitPane(JSplitPane.VERTICAL_SPLIT, listas, gestaoPecas);
        divisao.setResizeWeight(0.48);
        divisao.setBorder(null);
        JPanel painel = painelBase();
        painel.add(divisao, BorderLayout.CENTER);
        return painel;
    }

    /**
     * Monta o separador de estatísticas (secção 1 do enunciado + tema 8).
     *
     * @return painel de estatísticas
     */
    private JPanel painelEstatisticas() {
        JPanel painel = painelBase();
        painel.add(painelComponente("Estatísticas", new JScrollPane(listaEstatisticas)), BorderLayout.CENTER);
        painel.add(botao("Atualizar estatísticas", e -> atualizarEstatisticas()), BorderLayout.SOUTH);
        return painel;
    }

    /**
     * Cria o painel base com margens regulares.
     *
     * @return painel base
     */
    private JPanel painelBase() {
        JPanel painel = new JPanel(new BorderLayout(8, 8));
        painel.setBorder(new EmptyBorder(10, 10, 10, 10));
        return painel;
    }

    /**
     * Cria uma secção com título e espaço interior.
     *
     * @param titulo título da secção
     * @return secção com título
     */
    private JPanel painelSecao(String titulo) {
        JPanel painel = new JPanel(new BorderLayout(6, 8));
        painel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createTitledBorder(titulo), new EmptyBorder(4, 6, 6, 6)));
        return painel;
    }

    /**
     * Cria um painel com título para uma lista.
     *
     * @param titulo título da lista
     * @param componente componente que mostra a lista
     * @return painel com a lista
     */
    private JPanel painelComponente(String titulo, JComponent componente) {
        JPanel painel = painelSecao(titulo);
        painel.add(componente, BorderLayout.CENTER);
        return painel;
    }

    /**
     * Cria uma lista de texto só de leitura.
     *
     * @return lista de texto
     */
    private JTextArea criarLista() {
        JTextArea lista = new JTextArea();
        lista.setEditable(false);
        lista.setLineWrap(true);
        lista.setWrapStyleWord(true);
        lista.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        lista.setBorder(new EmptyBorder(8, 8, 8, 8));
        return lista;
    }

    /**
     * Cria uma linha encostada à esquerda que começa por um rótulo.
     *
     * @param texto texto do rótulo
     * @return a linha, pronta para lhe juntar campos e botões
     */
    private JPanel novaLinha(String texto) {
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
    private void adicionarCampo(JPanel painel, String texto, JComponent campo) {
        painel.add(new JLabel(texto));
        painel.add(campo);
    }

    /**
     * Cria um botão ligado à ação indicada.
     *
     * @param texto texto do botão
     * @param acao o que acontece quando se carrega no botão
     * @return botão
     */
    private JButton botao(String texto, ActionListener acao) {
        JButton botao = new JButton(texto);
        botao.addActionListener(acao);
        return botao;
    }

    /** Adiciona um cliente depois de validar os campos. */
    private void adicionarCliente() {
        String nome = nomeCliente.getText().trim();
        String telefone = telefoneCliente.getText().trim();
        String nif = nifCliente.getText().trim();
        String morada = moradaCliente.getText().trim();
        String erro = Pessoa.erroNome(nome);
        if (erro == null) {
            erro = Pessoa.erroTelemovel(telefone);
        }
        if (erro == null) {
            erro = Cliente.erroNif(nif);
        }
        if (erro == null) {
            erro = Main.erroVazio(morada, "A morada não pode ficar vazia.");
        }
        if (mostrarErro(erro)) {
            return;
        }
        Main.clientes.add(new Cliente(nome, Long.parseLong(telefone), nif, morada));
        Main.gravar();
        limpar(nomeCliente, telefoneCliente, nifCliente, moradaCliente);
        atualizarListas();
    }

    /** Procura um cliente pelo telemóvel e mostra as suas reparações. */
    private void consultarPorTelemovel() {
        String texto = telefoneConsulta.getText().trim();
        String erro = Pessoa.erroTelemovel(texto);
        if (mostrarErro(erro)) {
            return;
        }
        long telefone = Long.parseLong(texto);
        Cliente cliente = null;
        for (int i = 0; i < Main.clientes.size(); i++) {
            if (Main.clientes.get(i).getTelefone() == telefone) {
                cliente = Main.clientes.get(i);
                break;
            }
        }
        if (cliente == null) {
            avisar("Não há cliente com esse telemóvel.");
            return;
        }
        StringBuilder resultado = new StringBuilder(cliente.toString()).append("\n");
        boolean alguma = false;
        for (int i = 0; i < Main.reparacoes.size(); i++) {
            Reparacao reparacao = Main.reparacoes.get(i);
            if (reparacao.getNomeCliente().equals(cliente.getNome())) {
                resultado.append(i + 1).append(". ").append(reparacao).append("\n");
                alguma = true;
            }
        }
        if (!alguma) {
            resultado.append("Esse cliente ainda não tem reparações.");
        }
        JOptionPane.showMessageDialog(this, resultado.toString(),
            "Consulta por telemóvel", JOptionPane.INFORMATION_MESSAGE);
    }

    /** Cria uma reparação depois de validar os dados recebidos. */
    private void receberAparelho() {
        if (Main.clientes.isEmpty()) {
            avisar("Ainda não há clientes. Adiciona um na opção 1.");
            return;
        }
        String aparelhoTexto = aparelho.getText().trim();
        String tipoTexto = (String) tipoAparelho.getSelectedItem();
        Cliente cliente = (Cliente) clienteReparacao.getSelectedItem();
        String data = dataLimite.getText().trim();
        String erro = Main.erroVazio(aparelhoTexto, "O aparelho não pode ficar vazio.");
        if (erro == null && tipoTexto == null) {
            erro = "O tipo não pode ficar vazio.";
        }
        if (erro == null && cliente == null) {
            erro = "Ainda não há clientes. Adiciona um na opção 1.";
        }
        if (erro == null) {
            erro = Main.erroData(data);
        }
        if (mostrarErro(erro)) {
            return;
        }
        Main.reparacoes.add(new Reparacao(aparelhoTexto, tipoTexto, cliente.getNome(), data));
        Main.gravar();
        limpar(aparelho, dataLimite);
        if (tipoAparelho.getItemCount() > 0) {
            tipoAparelho.setSelectedIndex(0);
        }
        atualizarListas();
    }

    /**
     * Abre um calendário pequeno e escreve a data escolhida no campo.
     * Os dias anteriores a hoje ficam desativados.
     */
    private void escolherData() {
        calendario = new JDialog(this, "Calendário", true);
        mesCalendario = YearMonth.now();
        rotuloMes = new JLabel("", JLabel.CENTER);
        grelhaDias = new JPanel(new GridLayout(0, 7, 2, 2));

        JPanel topo = new JPanel(new BorderLayout());
        topo.add(botao("<", e -> mudarMes(-1)), BorderLayout.WEST);
        topo.add(rotuloMes, BorderLayout.CENTER);
        topo.add(botao(">", e -> mudarMes(1)), BorderLayout.EAST);

        JPanel conteudo = new JPanel(new BorderLayout(8, 8));
        conteudo.setBorder(new EmptyBorder(8, 8, 8, 8));
        conteudo.add(topo, BorderLayout.NORTH);
        conteudo.add(grelhaDias, BorderLayout.CENTER);
        calendario.setContentPane(conteudo);
        desenharCalendario();
        calendario.pack();
        calendario.setLocationRelativeTo(this);
        calendario.setVisible(true);
    }

    /**
     * Avança ou recua meses no calendário.
     *
     * @param meses 1 para o mês seguinte, -1 para o anterior
     */
    private void mudarMes(int meses) {
        mesCalendario = mesCalendario.plusMonths(meses);
        desenharCalendario();
        calendario.pack();
    }

    /**
     * Escreve o nome do mês e um botão por cada dia do mês.
     */
    private void desenharCalendario() {
        rotuloMes.setText(MESES[mesCalendario.getMonthValue() - 1] + " de " + mesCalendario.getYear());
        grelhaDias.removeAll();
        for (int i = 0; i < DIAS_SEMANA.length; i++) {
            grelhaDias.add(new JLabel(DIAS_SEMANA[i], JLabel.CENTER));
        }
        // casas vazias até ao dia da semana em que o mês começa (segunda = 1)
        int vazios = mesCalendario.atDay(1).getDayOfWeek().getValue() - 1;
        for (int i = 0; i < vazios; i++) {
            grelhaDias.add(new JLabel(""));
        }
        LocalDate hoje = LocalDate.now();
        for (int dia = 1; dia <= mesCalendario.lengthOfMonth(); dia++) {
            LocalDate data = mesCalendario.atDay(dia);
            JButton botaoDia = new JButton(String.valueOf(dia));
            if (data.isBefore(hoje)) {
                botaoDia.setEnabled(false);
            } else {
                botaoDia.addActionListener(e -> {
                    escreverDataLimite(data);
                    calendario.dispose();
                });
            }
            grelhaDias.add(botaoDia);
        }
        grelhaDias.revalidate();
        grelhaDias.repaint();
    }

    /**
     * Escreve a data no campo da data limite, em dd-mm-aaaa.
     *
     * @param data dia escolhido no calendário
     */
    void escreverDataLimite(LocalDate data) {
        dataLimite.setText(data.format(DateTimeFormatter.ofPattern("dd-MM-yyyy")));
    }

    /** Define o orçamento da reparação selecionada. */
    private void definirOrcamento() {
        Reparacao reparacao = reparacaoSelecionada();
        if (reparacao == null) {
            return;
        }
        String texto = orcamento.getText().trim();
        String erro = Main.erroPreco(texto);
        if (mostrarErro(erro)) {
            return;
        }
        if (!reparacao.definirOrcamento(Main.numeroDecimal(texto))) {
            avisar("O orçamento tem de ser maior que zero.");
            return;
        }
        gravarEAtualizar();
    }

    /** Autoriza a reparação com o prazo em dias, horas e minutos. Vazio conta como zero. */
    private void autorizarReparacao() {
        Reparacao reparacao = reparacaoSelecionada();
        if (reparacao == null) {
            return;
        }
        Integer dias = prazoCampo(diasPrevistos.getText().trim());
        if (dias == null) {
            return;
        }
        Integer horas = prazoCampo(horasPrevistas.getText().trim());
        if (horas == null) {
            return;
        }
        Integer minutos = prazoCampo(minutosPrevistos.getText().trim());
        if (minutos == null) {
            return;
        }
        if (reparacao.getOrcamento() <= 0) {
            avisar("Ainda não há orçamento.");
            return;
        }
        if (dias == 0 && horas == 0 && minutos == 0) {
            avisar("O prazo não pode ser 0 dias, 0 horas e 0 minutos.");
            return;
        }
        if (!reparacao.autorizar(dias, horas, minutos)) {
            avisar("Não foi possível autorizar.");
            return;
        }
        gravarEAtualizar();
    }

    /** Recusa o conserto da reparação selecionada. */
    private void recusarReparacao() {
        Reparacao reparacao = reparacaoSelecionada();
        if (reparacao == null) {
            return;
        }
        reparacao.recusar();
        gravarEAtualizar();
    }

    /** Atribui à reparação o técnico selecionado. */
    private void atribuirTecnico() {
        Reparacao reparacao = reparacaoSelecionada();
        if (reparacao == null) {
            return;
        }
        Tecnico tecnico = (Tecnico) tecnicoDaReparacao.getSelectedItem();
        if (tecnico == null) {
            avisar("Ainda não há técnicos.");
            return;
        }
        reparacao.atribuirTecnico(tecnico);
        gravarEAtualizar();
    }

    /** Usa a quantidade indicada da peça selecionada na reparação. */
    private void usarPeca() {
        Reparacao reparacao = reparacaoSelecionada();
        if (reparacao == null) {
            return;
        }
        Peca peca = (Peca) pecaDaReparacao.getSelectedItem();
        if (peca == null) {
            avisar("Ainda não há peças.");
            return;
        }
        Integer quantidade = quantidadeValidada(
            quantidadePeca.getText().trim(), "A quantidade tem de ser maior que zero.");
        if (quantidade == null) {
            return;
        }
        if (!reparacao.usarPeca(peca, quantidade)) {
            avisar("Não pode ficar negativo. Stock atual: " + peca.getQuantidade() + ".");
            return;
        }
        gravarEAtualizar();
        JOptionPane.showMessageDialog(this, "Peça usada. Total: "
            + String.format(Locale.US, "%.2f", reparacao.getCustoMaterial()) + " eur.",
            "Repara Santos", JOptionPane.INFORMATION_MESSAGE);
    }

    /** Regista as horas de mão de obra na reparação selecionada. */
    private void registarHoras() {
        Reparacao reparacao = reparacaoSelecionada();
        if (reparacao == null) {
            return;
        }
        String texto = horas.getText().trim();
        double valor;
        try {
            valor = Main.numeroDecimal(texto);
        } catch (NumberFormatException e) {
            avisar("Tem de ser um número.");
            return;
        }
        if (!reparacao.adicionarHoras(valor)) {
            avisar("As horas têm de ser maiores que zero.");
            return;
        }
        gravarEAtualizar();
        JOptionPane.showMessageDialog(this, "Horas registadas. Total: "
            + String.format(Locale.US, "%.1f", reparacao.getHoras()) + " h.",
            "Repara Santos", JOptionPane.INFORMATION_MESSAGE);
    }

    /** Muda o estado da reparação selecionada. */
    private void mudarEstado() {
        Reparacao reparacao = reparacaoSelecionada();
        if (reparacao == null) {
            return;
        }
        String estado = (String) estadoReparacao.getSelectedItem();
        if (!reparacao.setEstado(estado)) {
            avisar("Esse estado não existe.");
            return;
        }
        gravarEAtualizar();
    }

    /** Mostra o custo atual da reparação selecionada. */
    private void mostrarCusto() {
        Reparacao reparacao = reparacaoSelecionada();
        if (reparacao != null) {
            JOptionPane.showMessageDialog(this, reparacao.detalheCusto(),
                "Custo da reparação", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    /**
     * Obtém a reparação indicada no campo numérico.
     *
     * @return reparação escolhida, ou null se o número não servir
     */
    private Reparacao reparacaoSelecionada() {
        Integer numero = quantidadeValidada(numeroReparacao.getText().trim(), "Esse número não existe.");
        if (numero == null) {
            return null;
        }
        if (numero < 1 || numero > Main.reparacoes.size()) {
            avisar("Esse número não existe.");
            return null;
        }
        return Main.reparacoes.get(numero - 1);
    }

    /** Adiciona um técnico depois de validar os dados. */
    private void adicionarTecnico() {
        String nome = nomeTecnico.getText().trim();
        String telefone = telefoneTecnico.getText().trim();
        String especialidade = especialidadeTecnico.getText().trim();
        String preco = precoHoraTecnico.getText().trim();
        String erro = Pessoa.erroNome(nome);
        if (erro == null) {
            erro = Pessoa.erroTelemovel(telefone);
        }
        if (erro == null) {
            erro = Main.erroVazio(especialidade, "A especialidade não pode ficar vazia.");
        }
        if (erro == null) {
            erro = Main.erroPreco(preco);
        }
        if (mostrarErro(erro)) {
            return;
        }
        Main.tecnicos.add(new Tecnico(nome, Long.parseLong(telefone), especialidade,
            Main.numeroDecimal(preco)));
        Main.gravar();
        limpar(nomeTecnico, telefoneTecnico, especialidadeTecnico, precoHoraTecnico);
        atualizarListas();
    }

    /** Adiciona uma peça ao stock depois de validar os campos. */
    private void adicionarPeca() {
        String nome = nomeNovaPeca.getText().trim();
        String preco = precoNovaPeca.getText().trim();
        String stock = quantidadeNovaPeca.getText().trim();
        String erro = Main.erroVazio(nome, "O nome não pode ficar vazio.");
        if (erro == null) {
            erro = Main.erroPreco(preco);
        }
        if (erro == null) {
            erro = Main.erroQuantidade(stock, "O stock tem de ser maior que zero.");
        }
        if (mostrarErro(erro)) {
            return;
        }
        Main.pecas.add(new Peca(nome, Main.numeroDecimal(preco), Integer.parseInt(stock)));
        Main.gravar();
        limpar(nomeNovaPeca, precoNovaPeca, quantidadeNovaPeca);
        atualizarListas();
    }

    /**
     * Baixa ou aumenta o stock da peça selecionada.
     *
     * @param baixar true para baixar e false para aumentar
     */
    private void mudarStock(boolean baixar) {
        Peca peca = (Peca) pecaDeStock.getSelectedItem();
        if (peca == null) {
            avisar("Ainda não há peças.");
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
                avisar("Não pode ficar negativo. Stock atual: " + peca.getQuantidade() + ".");
            } else {
                avisar(motivo);
            }
            return;
        }
        Main.gravar();
        limpar(quantidadeStock);
        atualizarListas();
    }

    /** Muda o preço da peça selecionada. */
    private void mudarPreco() {
        Peca peca = (Peca) pecaDeStock.getSelectedItem();
        if (peca == null) {
            avisar("Ainda não há peças.");
            return;
        }
        String texto = novoPreco.getText().trim();
        String erro = Main.erroPreco(texto);
        if (mostrarErro(erro)) {
            return;
        }
        if (!peca.setPreco(Main.numeroDecimal(texto))) {
            avisar("O preço tem de ser maior que zero.");
            return;
        }
        Main.gravar();
        limpar(novoPreco);
        atualizarListas();
    }

    /** Cria um pedido a um fornecedor. */
    private void adicionarPedido() {
        String nome = nomePecaPedido.getText().trim();
        String quantidadeTexto = quantidadePedido.getText().trim();
        String fornecedor = fornecedorPedido.getText().trim();
        String preco = precoUnitarioPedido.getText().trim();
        String erro = Main.erroVazio(nome, "O nome não pode ficar vazio.");
        if (erro == null) {
            erro = Main.erroQuantidade(quantidadeTexto, "O stock tem de ser maior que zero.");
        }
        if (erro == null) {
            erro = Main.erroVazio(fornecedor, "O fornecedor não pode ficar vazio.");
        }
        if (erro == null) {
            erro = Main.erroPreco(preco);
        }
        if (mostrarErro(erro)) {
            return;
        }
        Main.pedidos.add(new PedidoPeca(nome, Integer.parseInt(quantidadeTexto), fornecedor,
            Main.numeroDecimal(preco)));
        Main.gravar();
        limpar(nomePecaPedido, quantidadePedido, fornecedorPedido, precoUnitarioPedido);
        atualizarListas();
    }

    /** Recebe o pedido escolhido e soma as peças ao stock. */
    private void receberPedido() {
        Integer numero = (Integer) numeroPedido.getSelectedItem();
        Peca peca = (Peca) pecaDoPedido.getSelectedItem();
        if (numero == null || numero < 1 || numero > Main.pedidos.size()) {
            avisar("Ainda não há pedidos.");
            return;
        }
        if (peca == null) {
            avisar("Ainda não há peças.");
            return;
        }
        PedidoPeca pedido = Main.pedidos.get(numero - 1);
        if (pedido.isRecebido()) {
            avisar("Esse pedido já foi recebido.");
            return;
        }
        if (!pedido.receber(peca)) {
            avisar("Não consegui receber o pedido.");
            return;
        }
        gravarEAtualizar();
    }

    /**
     * Lê um campo do prazo. Vazio vale zero; negativo ou texto não servem.
     *
     * @param texto texto do campo
     * @return o número, ou null se não servir
     */
    private Integer prazoCampo(String texto) {
        if (texto.equals("")) {
            return 0;
        }
        try {
            int valor = Integer.parseInt(texto);
            if (valor < 0) {
                avisar("Tem de ser 0 ou mais.");
                return null;
            }
            return valor;
        } catch (NumberFormatException e) {
            avisar("Tem de ser um número inteiro.");
            return null;
        }
    }

    /**
     * Valida uma quantidade com a mesma regra do menu.
     *
     * @param texto texto introduzido
     * @param motivo mensagem se a quantidade não for positiva
     * @return quantidade positiva, ou null se houver erro
     */
    private Integer quantidadeValidada(String texto, String motivo) {
        String erro = Main.erroQuantidade(texto, motivo);
        if (mostrarErro(erro)) {
            return null;
        }
        return Integer.parseInt(texto);
    }

    /** Grava as listas e volta a mostrá-las. */
    private void gravarEAtualizar() {
        Main.gravar();
        atualizarListas();
    }

    /** Atualiza todas as listas e as escolhas dos formulários. */
    private void atualizarListas() {
        atualizarClientes();
        atualizarReparacoes();
        atualizarTecnicos();
        atualizarPecasEPedidos();
        atualizarEstatisticas();
    }

    /** Atualiza o texto das estatísticas. */
    private void atualizarEstatisticas() {
        listaEstatisticas.setText(Main.textoEstatisticas());
        listaEstatisticas.setCaretPosition(0);
    }

    /** Atualiza a lista de clientes e a caixa de escolha nas reparações. */
    private void atualizarClientes() {
        StringBuilder texto = new StringBuilder();
        escreverLista(texto, Main.clientes, "Ainda não há clientes.");
        listaClientes.setText(texto.toString());
        listaClientes.setCaretPosition(0);
        Cliente escolhido = (Cliente) clienteReparacao.getSelectedItem();
        clienteReparacao.removeAllItems();
        for (int i = 0; i < Main.clientes.size(); i++) {
            clienteReparacao.addItem(Main.clientes.get(i));
        }
        if (escolhido != null) {
            clienteReparacao.setSelectedItem(escolhido);
        }
    }

    /** Atualiza a lista de reparações. */
    private void atualizarReparacoes() {
        StringBuilder texto = new StringBuilder();
        escreverLista(texto, Main.reparacoes, "Ainda não há reparações.");
        listaReparacoes.setText(texto.toString());
        listaReparacoes.setCaretPosition(0);
    }

    /** Atualiza a lista de técnicos e a contagem de reparações em curso. */
    private void atualizarTecnicos() {
        StringBuilder texto = new StringBuilder();
        if (Main.tecnicos.isEmpty()) {
            texto.append("Ainda não há técnicos.");
        } else {
            for (int i = 0; i < Main.tecnicos.size(); i++) {
                Tecnico tecnico = Main.tecnicos.get(i);
                int quantidade = Main.reparacoesEmCurso(tecnico);
                texto.append(i + 1).append(". ").append(tecnico).append(" (")
                    .append(quantidade).append(" reparação");
                if (quantidade != 1) {
                    texto.append("s");
                }
                texto.append(" em curso)\n");
            }
        }
        listaTecnicos.setText(texto.toString());
        listaTecnicos.setCaretPosition(0);
    }

    /** Atualiza as peças, pedidos e as caixas de escolha. */
    private void atualizarPecasEPedidos() {
        StringBuilder pecas = new StringBuilder();
        escreverLista(pecas, Main.pecas, "Ainda não há peças.");
        listaPecas.setText(pecas.toString());
        listaPecas.setCaretPosition(0);

        StringBuilder pedidos = new StringBuilder();
        escreverLista(pedidos, Main.pedidos, "Ainda não há pedidos.");
        listaPedidos.setText(pedidos.toString());
        listaPedidos.setCaretPosition(0);

        preencherPecas(pecaDaReparacao);
        preencherPecas(pecaDeStock);
        preencherPecas(pecaDoPedido);
        numeroPedido.removeAllItems();
        for (int i = 0; i < Main.pedidos.size(); i++) {
            numeroPedido.addItem(i + 1);
        }
        tecnicoDaReparacao.removeAllItems();
        for (int i = 0; i < Main.tecnicos.size(); i++) {
            tecnicoDaReparacao.addItem(Main.tecnicos.get(i));
        }
    }

    /**
     * Preenche uma caixa com as peças atuais.
     *
     * @param caixa caixa a preencher
     */
    private void preencherPecas(JComboBox<Peca> caixa) {
        caixa.removeAllItems();
        for (int i = 0; i < Main.pecas.size(); i++) {
            caixa.addItem(Main.pecas.get(i));
        }
    }

    /**
     * Acrescenta os objetos de uma lista ao texto numerado.
     *
     * @param texto texto que recebe as linhas
     * @param itens objetos a mostrar
     * @param vazio mensagem quando a lista não tem objetos
     */
    private void escreverLista(StringBuilder texto, List<?> itens, String vazio) {
        if (itens.isEmpty()) {
            texto.append(vazio);
            return;
        }
        for (int i = 0; i < itens.size(); i++) {
            texto.append(i + 1).append(". ").append(itens.get(i)).append("\n");
        }
    }

    /**
     * Mostra um erro de validação quando existir.
     *
     * @param erro erro devolvido por um método de validação
     * @return true quando houve um erro
     */
    private boolean mostrarErro(String erro) {
        if (erro == null) {
            return false;
        }
        avisar(erro);
        return true;
    }

    /**
     * Mostra uma mensagem de erro.
     *
     * @param mensagem texto do erro
     */
    private void avisar(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem, "Repara Santos", JOptionPane.ERROR_MESSAGE);
    }

    /**
     * Limpa os campos indicados depois de uma operação aceite.
     *
     * @param campos campos a limpar
     */
    private void limpar(JTextField... campos) {
        for (int i = 0; i < campos.length; i++) {
            campos[i].setText("");
        }
    }
}
