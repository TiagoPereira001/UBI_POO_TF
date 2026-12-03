package app;

import modelo.Cliente;
import modelo.Pessoa;
import persistencia.Ficheiros;

// FICHEIRO: MenuClientes.java
// MENU: opcoes 1 a 3 (adicionar, listar, consultar por telemovel)

/**
 * Opções de clientes do menu (1 a 3).
 *
 * @author Tiago Bolota
 * @author Tiago Pereira
 * @version 1.0
 * @since 2026-12-03
 * @see Main
 * @see Cliente
 */
public class MenuClientes {
    /** Esta classe só tem métodos estáticos. */
    private MenuClientes() {
    }

    /** Pede os dados do cliente. O 0 volta ao menu sem gravar. */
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
        String nif = Teclado.lerNif();
        if (nif == null) {
            return;
        }
        String morada = Teclado.lerObrigatorio("Morada: ", "A morada não pode ficar vazia.");
        if (morada == null) {
            return;
        }
        Main.clientes.add(new Cliente(nome, telefone, nif, morada));
        System.out.println("Cliente adicionado.");
        Ficheiros.gravar();
    }

    /** Escreve os clientes, com o número do ecrã. */
    static void listar() {
        if (Main.clientes.isEmpty()) {
            System.out.println("Ainda não há clientes.");
            return;
        }
        for (int i = 0; i < Main.clientes.size(); i++) {
            System.out.print((i + 1) + ". ");
            mostrar(Main.clientes.get(i));
        }
    }

    /** Procura o cliente pelo telemóvel e lista as reparações dele. */
    static void consultarPorTelemovel() {
        System.out.println("0. Voltar");
        Long telefone = Teclado.lerTelemovel();
        if (telefone == null) {
            return;
        }
        Cliente cliente = null;
        for (int i = 0; i < Main.clientes.size(); i++) {
            if (Main.clientes.get(i).getTelefone() == telefone) {
                cliente = Main.clientes.get(i);
                break;
            }
        }
        if (cliente == null) {
            System.out.println("Não há cliente com esse telemóvel.");
            return;
        }
        mostrar(cliente);
        boolean alguma = false;
        for (int i = 0; i < Main.reparacoes.size(); i++) {
            if (Main.reparacoes.get(i).getNomeCliente().equals(cliente.getNome())) {
                System.out.println((i + 1) + ". " + Main.reparacoes.get(i));
                alguma = true;
            }
        }
        if (!alguma) {
            System.out.println("Esse cliente ainda não tem reparações.");
        }
    }

    // POO: LIGACAO DINAMICA (chama o toString e getTipo reais de Cliente ou Tecnico)
    /**
     * Escreve uma pessoa. A ligação dinâmica chama o toString real.
     *
     * @param p pessoa a mostrar
     * @see Pessoa
     */
    private static void mostrar(Pessoa p) {
        System.out.println(p);
    }
}
