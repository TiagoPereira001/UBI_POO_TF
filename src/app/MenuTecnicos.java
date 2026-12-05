package app;

import modelo.Tecnico;
import persistencia.Ficheiros;

/**
 * As opções 7, 8 e 17 do menu, as dos técnicos.
 *
 * @author Tiago Bolota
 * @author Tiago Pereira
 * @version 1.0
 * @since 2026-12-03
 * @see Main
 * @see Tecnico
 */
public class MenuTecnicos {
    /** Privado, porque só usamos os métodos static. */
    private MenuTecnicos() {
    }

    /** Pede os dados do técnico. O 0 volta ao menu sem gravar. */
    static void adicionar() {
        System.out.println("0. Voltar");
        String nome = Teclado.lerNome("Nome: ");
        if (nome == null) {
            return;
        }
        Long telefone = Teclado.lerTelemovel();
        if (telefone == null) {
            return;
        }
        String especialidade = Teclado.lerObrigatorio("Especialidade: ", "A especialidade não pode ficar vazia.");
        if (especialidade == null) {
            return;
        }
        Double precoHora = Teclado.lerPreco("Preço por hora: ");
        if (precoHora == null) {
            return;
        }
        Main.tecnicos.add(new Tecnico(nome, telefone, especialidade, precoHora));
        System.out.println("Técnico adicionado.");
        Ficheiros.gravar();
    }

    /** Escreve os técnicos, com o número do ecrã e as reparações em curso. */
    static void listar() {
        if (Main.tecnicos.isEmpty()) {
            System.out.println("Ainda não há técnicos.");
            return;
        }
        for (int i = 0; i < Main.tecnicos.size(); i++) {
            Tecnico t = Main.tecnicos.get(i);
            int quantidade = Main.reparacoesEmCurso(t);
            if (quantidade == 1) {
                System.out.println((i + 1) + ". " + t + " (1 reparação em curso)");
            } else {
                System.out.println((i + 1) + ". " + t + " (" + quantidade + " reparações em curso)");
            }
        }
    }

    /** Apaga um técnico sem reparações em curso. O 0 volta ao menu. */
    static void apagar() {
        if (Main.tecnicos.isEmpty()) {
            System.out.println("Ainda não há técnicos.");
            return;
        }
        listar();
        System.out.println("0. Voltar");
        Integer numero = Teclado.lerIndice("Número do técnico a apagar: ", Main.tecnicos.size(), "Esse número não existe.");
        if (numero == null) {
            return;
        }
        String erro = Main.apagarTecnico(Main.tecnicos.get(numero - 1));
        if (erro != null) {
            System.out.println(erro);
            return;
        }
        System.out.println("Técnico apagado.");
        Ficheiros.gravar();
    }
}
