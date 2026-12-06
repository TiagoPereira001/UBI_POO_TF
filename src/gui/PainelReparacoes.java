package gui;

import app.Main;
import app.Teclado;
import java.awt.BorderLayout;
import java.awt.Frame;
import java.awt.GridLayout;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;
import modelo.Cliente;
import modelo.Peca;
import modelo.Reparacao;
import modelo.Tecnico;
import persistencia.Ficheiros;

// herança: o painel é um JPanel
/**
 * Separador das reparações. Dá para receber um aparelho, escolher a data
 * num calendário e fazer tudo o que o submenu gerir faz.
 *
 * @author Tiago Bolota
 * @author Tiago Pereira
 * @version 1.0
 * @since 2026-12-03
 * @see Janela
 */
public final class PainelReparacoes extends JPanel {
    /** As classes do Swing são Serializable e o Java pede este número. */
    private static final long serialVersionUID = 1L;

    /** Nomes dos meses, para o topo do calendário. */
    private static final String[] MESES = {"janeiro", "fevereiro", "março", "abril", "maio", "junho",
        "julho", "agosto", "setembro", "outubro", "novembro", "dezembro"};
    /** Dias da semana, a começar à segunda. */
    private static final String[] DIAS_SEMANA = {"Seg", "Ter", "Qua", "Qui", "Sex", "Sáb", "Dom"};

    /** Lista visível no separador. */
    private final JTextArea lista = Componentes.criarLista();
    /** Aparelho e avaria a registar. */
    private final JTextField aparelho = new JTextField();
    /** Tipo do aparelho, escolhido da lista. */
    private final JComboBox<String> tipoAparelho = new JComboBox<String>(Reparacao.TIPOS);
    /** Cliente associado à reparação. */
    private final JComboBox<Cliente> clienteReparacao = new JComboBox<Cliente>();
    /** Data limite da reparação. */
    private final JTextField dataLimite = new JTextField();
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

    /** Monta o formulário de receber e o de gerir. */
    public PainelReparacoes() {
        super(new BorderLayout(8, 8));
        setBorder(new EmptyBorder(10, 10, 10, 10));

        JPanel receber = Componentes.painelSecao("Receber aparelho");
        JPanel camposReceber = new JPanel(new GridLayout(2, 4, 6, 5));
        Componentes.adicionarCampo(camposReceber, "Aparelho e avaria:", aparelho);
        Componentes.adicionarCampo(camposReceber, "Tipo de aparelho:", tipoAparelho);
        Componentes.adicionarCampo(camposReceber, "Cliente:", clienteReparacao);
        JPanel dataComCalendario = new JPanel(new BorderLayout(4, 0));
        dataComCalendario.add(dataLimite, BorderLayout.CENTER);
        dataComCalendario.add(Componentes.botao("Calendário", e -> escolherData()), BorderLayout.EAST);
        Componentes.adicionarCampo(camposReceber, "Data limite (dd-mm-aaaa):", dataComCalendario);
        receber.add(camposReceber, BorderLayout.NORTH);
        receber.add(Componentes.botao("Receber aparelho", e -> receberAparelho()), BorderLayout.SOUTH);

        JPanel gerir = Componentes.painelSecao("Gerir reparação");
        numeroReparacao.setColumns(4);
        orcamento.setColumns(8);
        diasPrevistos.setColumns(4);
        horasPrevistas.setColumns(4);
        minutosPrevistos.setColumns(4);
        quantidadePeca.setColumns(4);
        horas.setColumns(4);
        JPanel camposGerir = new JPanel(new GridLayout(8, 1, 0, 2));

        JPanel linha = Componentes.novaLinha("N.º reparação:");
        linha.add(numeroReparacao);
        camposGerir.add(linha);

        linha = Componentes.novaLinha("Orçamento (eur):");
        linha.add(orcamento);
        linha.add(Componentes.botao("Definir orçamento", e -> definirOrcamento()));
        camposGerir.add(linha);

        linha = Componentes.novaLinha("Prazo previsto:");
        linha.add(new JLabel("Dias"));
        linha.add(diasPrevistos);
        linha.add(new JLabel("Horas"));
        linha.add(horasPrevistas);
        linha.add(new JLabel("Minutos"));
        linha.add(minutosPrevistos);
        linha.add(Componentes.botao("Autorizar", e -> autorizarReparacao()));
        linha.add(Componentes.botao("Recusar", e -> recusarReparacao()));
        camposGerir.add(linha);

        linha = Componentes.novaLinha("Técnico:");
        linha.add(tecnicoDaReparacao);
        linha.add(Componentes.botao("Atribuir técnico", e -> atribuirTecnico()));
        camposGerir.add(linha);

        linha = Componentes.novaLinha("Peça:");
        linha.add(pecaDaReparacao);
        linha.add(new JLabel("Quantidade:"));
        linha.add(quantidadePeca);
        linha.add(Componentes.botao("Usar peça", e -> usarPeca()));
        camposGerir.add(linha);

        linha = Componentes.novaLinha("Horas a somar:");
        linha.add(horas);
        linha.add(Componentes.botao("Registar horas", e -> registarHoras()));
        camposGerir.add(linha);

        linha = Componentes.novaLinha("Estado:");
        linha.add(estadoReparacao);
        linha.add(Componentes.botao("Mudar estado", e -> mudarEstado()));
        camposGerir.add(linha);

        linha = Componentes.novaLinha("Custo:");
        linha.add(Componentes.botao("Ver custo", e -> mostrarCusto()));
        camposGerir.add(linha);
        gerir.add(camposGerir, BorderLayout.CENTER);

        JPanel formularios = new JPanel(new BorderLayout(0, 8));
        formularios.add(receber, BorderLayout.NORTH);
        formularios.add(gerir, BorderLayout.CENTER);
        JSplitPane divisao = new JSplitPane(
            JSplitPane.VERTICAL_SPLIT, new JScrollPane(lista), formularios);
        divisao.setResizeWeight(0.35);
        divisao.setBorder(null);
        add(divisao, BorderLayout.CENTER);
    }

    /** Volta a escrever a lista e as caixas de cliente, técnico e peça. */
    public void atualizar() {
        StringBuilder texto = new StringBuilder();
        if (Main.reparacoes.isEmpty()) {
            texto.append("Ainda não há reparações.");
        } else {
            for (int i = 0; i < Main.reparacoes.size(); i++) {
                texto.append(i + 1).append(". ").append(Main.reparacoes.get(i)).append("\n");
            }
        }
        lista.setText(texto.toString());
        lista.setCaretPosition(0);

        Cliente escolhido = (Cliente) clienteReparacao.getSelectedItem();
        clienteReparacao.removeAllItems();
        for (int i = 0; i < Main.clientes.size(); i++) {
            clienteReparacao.addItem(Main.clientes.get(i));
        }
        if (escolhido != null) {
            clienteReparacao.setSelectedItem(escolhido);
        }

        tecnicoDaReparacao.removeAllItems();
        for (int i = 0; i < Main.tecnicos.size(); i++) {
            tecnicoDaReparacao.addItem(Main.tecnicos.get(i));
        }
        pecaDaReparacao.removeAllItems();
        for (int i = 0; i < Main.pecas.size(); i++) {
            pecaDaReparacao.addItem(Main.pecas.get(i));
        }
    }

    /** Cria uma reparação depois de validar os dados recebidos. */
    private void receberAparelho() {
        if (Main.clientes.isEmpty()) {
            Componentes.avisar(this, "Ainda não há clientes. Adiciona um no separador Clientes.");
            return;
        }
        String aparelhoTexto = aparelho.getText().trim();
        String tipoTexto = (String) tipoAparelho.getSelectedItem();
        Cliente cliente = (Cliente) clienteReparacao.getSelectedItem();
        String data = dataLimite.getText().trim();
        String erro = Teclado.erroVazio(aparelhoTexto, "O aparelho não pode ficar vazio.");
        if (erro == null && tipoTexto == null) {
            erro = "O tipo não pode ficar vazio.";
        }
        if (erro == null && cliente == null) {
            erro = "Ainda não há clientes. Adiciona um no separador Clientes.";
        }
        if (erro == null) {
            erro = Teclado.erroData(data);
        }
        if (Componentes.mostrarErro(this, erro)) {
            return;
        }
        Main.reparacoes.add(new Reparacao(aparelhoTexto, tipoTexto, cliente.getNome(), data));
        Ficheiros.gravar();
        Componentes.limpar(aparelho, dataLimite);
        if (tipoAparelho.getItemCount() > 0) {
            tipoAparelho.setSelectedIndex(0);
        }
        atualizar();
    }

    /**
     * Abre um calendário pequeno e escreve a data escolhida no campo.
     * Os dias anteriores a hoje ficam desativados.
     */
    private void escolherData() {
        calendario = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Calendário", true);
        mesCalendario = YearMonth.now();
        rotuloMes = new JLabel("", JLabel.CENTER);
        grelhaDias = new JPanel(new GridLayout(0, 7, 2, 2));

        JPanel topo = new JPanel(new BorderLayout());
        topo.add(Componentes.botao("<", e -> mudarMes(-1)), BorderLayout.WEST);
        topo.add(rotuloMes, BorderLayout.CENTER);
        topo.add(Componentes.botao(">", e -> mudarMes(1)), BorderLayout.EAST);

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

    /** Escreve o nome do mês e um botão por cada dia do mês. */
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
    private void escreverDataLimite(LocalDate data) {
        dataLimite.setText(data.format(DateTimeFormatter.ofPattern("dd-MM-yyyy")));
    }

    /** Define o orçamento da reparação selecionada. */
    private void definirOrcamento() {
        Reparacao reparacao = reparacaoSelecionada();
        if (reparacao == null) {
            return;
        }
        String texto = orcamento.getText().trim();
        String erro = Teclado.erroPreco(texto);
        if (Componentes.mostrarErro(this, erro)) {
            return;
        }
        if (!reparacao.definirOrcamento(Teclado.numeroDecimal(texto))) {
            Componentes.avisar(this, "O orçamento tem de ser maior que zero.");
            return;
        }
        Ficheiros.gravar();
        atualizar();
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
        Integer horasPrazo = prazoCampo(horasPrevistas.getText().trim());
        if (horasPrazo == null) {
            return;
        }
        Integer minutos = prazoCampo(minutosPrevistos.getText().trim());
        if (minutos == null) {
            return;
        }
        if (reparacao.getOrcamento() <= 0) {
            Componentes.avisar(this, "Ainda não há orçamento.");
            return;
        }
        if (dias == 0 && horasPrazo == 0 && minutos == 0) {
            Componentes.avisar(this, "O prazo não pode ser 0 dias, 0 horas e 0 minutos.");
            return;
        }
        if (!reparacao.autorizar(dias, horasPrazo, minutos)) {
            Componentes.avisar(this, "Não foi possível autorizar.");
            return;
        }
        Ficheiros.gravar();
        atualizar();
    }

    /** Recusa o conserto da reparação selecionada. */
    private void recusarReparacao() {
        Reparacao reparacao = reparacaoSelecionada();
        if (reparacao == null) {
            return;
        }
        reparacao.recusar();
        Ficheiros.gravar();
        atualizar();
    }

    /** Atribui à reparação o técnico selecionado. */
    private void atribuirTecnico() {
        Reparacao reparacao = reparacaoSelecionada();
        if (reparacao == null) {
            return;
        }
        Tecnico tecnico = (Tecnico) tecnicoDaReparacao.getSelectedItem();
        if (tecnico == null) {
            Componentes.avisar(this, "Ainda não há técnicos.");
            return;
        }
        reparacao.atribuirTecnico(tecnico);
        Ficheiros.gravar();
        atualizar();
    }

    /** Usa a quantidade indicada da peça selecionada na reparação. */
    private void usarPeca() {
        Reparacao reparacao = reparacaoSelecionada();
        if (reparacao == null) {
            return;
        }
        if (!reparacao.isAutorizada()) {
            Componentes.avisar(this, "Primeiro autoriza a reparação.");
            return;
        }
        Peca peca = (Peca) pecaDaReparacao.getSelectedItem();
        if (peca == null) {
            Componentes.avisar(this, "Ainda não há peças.");
            return;
        }
        Integer quantidade = quantidadeValidada(
            quantidadePeca.getText().trim(), "A quantidade tem de ser maior que zero.");
        if (quantidade == null) {
            return;
        }
        if (!reparacao.usarPeca(peca, quantidade)) {
            Componentes.avisar(this, "Não pode ficar negativo. Stock atual: " + peca.getQuantidade() + ".");
            return;
        }
        Ficheiros.gravar();
        atualizar();
        JOptionPane.showMessageDialog(this, "Peça usada. Material: "
            + String.format(Locale.US, "%.2f", reparacao.getCustoMaterial()) + " eur.",
            "Repara Santos", JOptionPane.INFORMATION_MESSAGE);
    }

    /** Regista as horas de mão de obra na reparação selecionada. */
    private void registarHoras() {
        Reparacao reparacao = reparacaoSelecionada();
        if (reparacao == null) {
            return;
        }
        if (!reparacao.isAutorizada()) {
            Componentes.avisar(this, "Primeiro autoriza a reparação.");
            return;
        }
        String texto = horas.getText().trim();
        double valor;
        try {
            valor = Teclado.numeroDecimal(texto);
        } catch (NumberFormatException e) {
            Componentes.avisar(this, "Tem de ser um número.");
            return;
        }
        if (!reparacao.adicionarHoras(valor)) {
            Componentes.avisar(this, "As horas têm de ser maiores que zero.");
            return;
        }
        Ficheiros.gravar();
        atualizar();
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
            Componentes.avisar(this, "Esse estado não existe.");
            return;
        }
        Ficheiros.gravar();
        atualizar();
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
     * Vai buscar a reparação pelo número escrito no campo.
     *
     * @return reparação escolhida, ou null se o número não servir
     */
    private Reparacao reparacaoSelecionada() {
        Integer numero = quantidadeValidada(numeroReparacao.getText().trim(), "Esse número não existe.");
        if (numero == null) {
            return null;
        }
        if (numero < 1 || numero > Main.reparacoes.size()) {
            Componentes.avisar(this, "Esse número não existe.");
            return null;
        }
        return Main.reparacoes.get(numero - 1);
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
                Componentes.avisar(this, "Tem de ser 0 ou mais.");
                return null;
            }
            return valor;
        } catch (NumberFormatException e) {
            Componentes.avisar(this, "Tem de ser um número inteiro.");
            return null;
        }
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
