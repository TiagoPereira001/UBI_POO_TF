package gui;

import app.Main;
import app.Teclado;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import modelo.Pessoa;
import modelo.Tecnico;
import persistencia.Ficheiros;

// herança: o painel é um JPanel
/**
 * Separador dos técnicos. Mostra quantas reparações cada um tem em curso
 * e deixa juntar técnicos novos.
 *
 * @author Tiago Bolota
 * @author Tiago Pereira
 * @version 1.0
 * @since 2026-12-03
 * @see Janela
 */
public final class PainelTecnicos extends JPanel {
    /** As classes do Swing são Serializable e o Java pede este número. */
    private static final long serialVersionUID = 1L;

    /** Lista visível no separador. */
    private final JTextArea lista = Componentes.criarLista();
    /** Nome do técnico a adicionar. */
    private final JTextField nomeTecnico = new JTextField();
    /** Telemóvel do técnico a adicionar. */
    private final JTextField telefoneTecnico = new JTextField();
    /** Especialidade do técnico a adicionar. */
    private final JTextField especialidadeTecnico = new JTextField();
    /** Preço por hora do técnico a adicionar. */
    private final JTextField precoHoraTecnico = new JTextField();

    /** Monta a lista e o formulário. */
    public PainelTecnicos() {
        super(new BorderLayout(8, 8));
        setBorder(new EmptyBorder(10, 10, 10, 10));
        add(new JScrollPane(lista), BorderLayout.CENTER);
        JPanel formulario = Componentes.painelSecao("Adicionar técnico");
        JPanel campos = new JPanel(new GridLayout(2, 4, 6, 5));
        Componentes.adicionarCampo(campos, "Nome:", nomeTecnico);
        Componentes.adicionarCampo(campos, "Telemóvel:", telefoneTecnico);
        Componentes.adicionarCampo(campos, "Especialidade:", especialidadeTecnico);
        Componentes.adicionarCampo(campos, "Preço por hora (eur):", precoHoraTecnico);
        formulario.add(campos, BorderLayout.CENTER);
        formulario.add(Componentes.botao("Adicionar técnico", e -> adicionarTecnico()), BorderLayout.SOUTH);
        add(formulario, BorderLayout.SOUTH);
    }

    /** Volta a escrever a lista, com as reparações em curso. */
    public void atualizar() {
        StringBuilder texto = new StringBuilder();
        if (Main.tecnicos.isEmpty()) {
            texto.append("Ainda não há técnicos.");
        } else {
            for (int i = 0; i < Main.tecnicos.size(); i++) {
                Tecnico tecnico = Main.tecnicos.get(i);
                int quantidade = Main.reparacoesEmCurso(tecnico);
                texto.append(i + 1).append(". ").append(tecnico).append(" (").append(quantidade);
                if (quantidade == 1) {
                    texto.append(" reparação em curso)\n");
                } else {
                    texto.append(" reparações em curso)\n");
                }
            }
        }
        lista.setText(texto.toString());
        lista.setCaretPosition(0);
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
            erro = Teclado.erroVazio(especialidade, "A especialidade não pode ficar vazia.");
        }
        if (erro == null) {
            erro = Teclado.erroPreco(preco);
        }
        if (Componentes.mostrarErro(this, erro)) {
            return;
        }
        Main.tecnicos.add(new Tecnico(nome, Long.parseLong(telefone), especialidade,
            Teclado.numeroDecimal(preco)));
        Ficheiros.gravar();
        Componentes.limpar(nomeTecnico, telefoneTecnico, especialidadeTecnico, precoHoraTecnico);
        atualizar();
    }
}
