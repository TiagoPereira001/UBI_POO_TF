package gui;

import app.Main;
import app.Teclado;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import modelo.Cliente;
import modelo.Pessoa;
import modelo.Reparacao;
import persistencia.Ficheiros;

// FICHEIRO: PainelClientes.java
// MENU: separador Clientes (adicionar e consultar por telemovel)

/**
 * Separador dos clientes: lista, novo cliente e consulta pelo telemóvel.
 *
 * @author Tiago Bolota
 * @author Tiago Pereira
 * @version 1.0
 * @since 2026-12-03
 * @see Janela
 */
public class PainelClientes extends JPanel {
    /** Versão da classe gravada em ficheiro. */
    private static final long serialVersionUID = 1L;

    /** Lista visível no separador. */
    private final JTextArea lista = Componentes.criarLista();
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

    /** Monta a lista e os dois formulários. */
    public PainelClientes() {
        super(new BorderLayout(8, 8));
        setBorder(new EmptyBorder(10, 10, 10, 10));
        add(new JScrollPane(lista), BorderLayout.CENTER);
        JPanel formularios = new JPanel(new GridLayout(1, 2, 10, 0));

        JPanel cliente = Componentes.painelSecao("Adicionar cliente");
        JPanel camposCliente = new JPanel(new GridLayout(4, 2, 6, 5));
        Componentes.adicionarCampo(camposCliente, "Nome:", nomeCliente);
        Componentes.adicionarCampo(camposCliente, "Telemóvel:", telefoneCliente);
        Componentes.adicionarCampo(camposCliente, "NIF:", nifCliente);
        Componentes.adicionarCampo(camposCliente, "Morada:", moradaCliente);
        cliente.add(camposCliente, BorderLayout.CENTER);
        cliente.add(Componentes.botao("Adicionar cliente", e -> adicionarCliente()), BorderLayout.SOUTH);

        JPanel consulta = Componentes.painelSecao("Consultar reparações por telemóvel");
        JPanel camposConsulta = new JPanel(new GridLayout(1, 2, 6, 5));
        Componentes.adicionarCampo(camposConsulta, "Telemóvel:", telefoneConsulta);
        consulta.add(camposConsulta, BorderLayout.NORTH);
        consulta.add(Componentes.botao("Consultar", e -> consultarPorTelemovel()), BorderLayout.SOUTH);

        formularios.add(cliente);
        formularios.add(consulta);
        add(formularios, BorderLayout.SOUTH);
    }

    /** Volta a escrever a lista de clientes. */
    public void atualizar() {
        StringBuilder texto = new StringBuilder();
        if (Main.clientes.isEmpty()) {
            texto.append("Ainda não há clientes.");
        } else {
            for (int i = 0; i < Main.clientes.size(); i++) {
                texto.append(i + 1).append(". ").append(Main.clientes.get(i)).append("\n");
            }
        }
        lista.setText(texto.toString());
        lista.setCaretPosition(0);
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
            erro = Teclado.erroVazio(morada, "A morada não pode ficar vazia.");
        }
        if (Componentes.mostrarErro(this, erro)) {
            return;
        }
        Main.clientes.add(new Cliente(nome, Long.parseLong(telefone), nif, morada));
        Ficheiros.gravar();
        Componentes.limpar(nomeCliente, telefoneCliente, nifCliente, moradaCliente);
        atualizar();
    }

    /** Procura um cliente pelo telemóvel e mostra as suas reparações. */
    private void consultarPorTelemovel() {
        String texto = telefoneConsulta.getText().trim();
        String erro = Pessoa.erroTelemovel(texto);
        if (Componentes.mostrarErro(this, erro)) {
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
            Componentes.avisar(this, "Não há cliente com esse telemóvel.");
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
}
