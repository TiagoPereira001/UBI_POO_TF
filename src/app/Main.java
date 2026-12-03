package app;

import gui.Janela;
import java.util.ArrayList;
import modelo.Cliente;
import modelo.Peca;
import modelo.PedidoPeca;
import modelo.Reparacao;
import modelo.Tecnico;
import persistencia.Ficheiros;

// FICHEIRO: Main.java
// MENU: clientes, reparacoes, tecnicos, pecas e fornecedores, estatisticas, janela (0 a 14).

/**
 * Menu da oficina Repara Santos.
 * Lê as cinco listas ao arrancar e grava quando uma alteração é aceite.
 * O menu está agrupado por clientes, reparações, técnicos, peças e estatísticas.
 * A opção 13 abre as estatísticas; a 14 abre a {@link Janela}. O 0 fecha o programa.
 * Dentro de uma opção ou submenu, 0 volta ao menu sem gravar.
 *
 * @author Tiago Bolota
 * @author Tiago Pereira
 * @version 4.0
 * @since 2026-11-23
 * @see Janela
 * @see MenuClientes
 * @see MenuReparacoes
 * @see MenuTecnicos
 * @see MenuPecas
 * @see Estatisticas
 * @see persistencia.Ficheiros
 */
public class Main {
    /** Clientes gravados em dados/clientes.dat. A janela usa a mesma lista. */
    public static ArrayList<Cliente> clientes = new ArrayList<Cliente>();
    /** Peças gravadas em dados/pecas.dat. */
    public static ArrayList<Peca> pecas = new ArrayList<Peca>();
    /** Reparações gravadas em dados/reparacoes.dat. */
    public static ArrayList<Reparacao> reparacoes = new ArrayList<Reparacao>();
    /** Técnicos gravados em dados/tecnicos.dat. */
    public static ArrayList<Tecnico> tecnicos = new ArrayList<Tecnico>();
    /** Pedidos gravados em dados/pedidos.dat. */
    public static ArrayList<PedidoPeca> pedidos = new ArrayList<PedidoPeca>();

    /** Esta classe só tem métodos estáticos. */
    private Main() {
    }

    /**
     * Arranca o menu.
     *
     * @param args não são usados
     */
    public static void main(String[] args) {
        Ficheiros.carregar();
        boolean sair = false;
        while (!sair) {
            System.out.println();
            System.out.println("Repara Santos");
            System.out.println("Clientes");
            System.out.println(" 1. Adicionar cliente");
            System.out.println(" 2. Listar clientes");
            System.out.println(" 3. Consultar reparações por telemóvel");
            System.out.println("Reparações");
            System.out.println(" 4. Receber aparelho (nova reparação)");
            System.out.println(" 5. Listar reparações");
            System.out.println(" 6. Gerir uma reparação");
            System.out.println("Técnicos");
            System.out.println(" 7. Adicionar técnico");
            System.out.println(" 8. Listar técnicos");
            System.out.println("Peças e fornecedores");
            System.out.println(" 9. Adicionar peça");
            System.out.println("10. Listar peças");
            System.out.println("11. Stock e preço de uma peça");
            System.out.println("12. Pedidos a fornecedores");
            System.out.println("Estatísticas");
            System.out.println("13. Ver estatísticas");
            System.out.println("Outros");
            System.out.println("14. Abrir janela");
            System.out.println(" 0. Sair");
            int opcao = Teclado.lerOpcaoMenu();

            if (opcao == 1) {
                MenuClientes.adicionar();
            } else if (opcao == 2) {
                MenuClientes.listar();
            } else if (opcao == 3) {
                MenuClientes.consultarPorTelemovel();
            } else if (opcao == 4) {
                MenuReparacoes.adicionar();
            } else if (opcao == 5) {
                MenuReparacoes.listar();
            } else if (opcao == 6) {
                MenuReparacoes.gerir();
            } else if (opcao == 7) {
                MenuTecnicos.adicionar();
            } else if (opcao == 8) {
                MenuTecnicos.listar();
            } else if (opcao == 9) {
                MenuPecas.adicionar();
            } else if (opcao == 10) {
                MenuPecas.listar();
            } else if (opcao == 11) {
                MenuPecas.stockEPreco();
            } else if (opcao == 12) {
                MenuPecas.pedidos();
            } else if (opcao == 13) {
                System.out.println(Estatisticas.textoEstatisticas());
            } else if (opcao == 14) {
                if (java.awt.GraphicsEnvironment.isHeadless()) {
                    // sem ecrã (por exemplo no Docker) a janela não pode abrir
                    System.out.println("Sem ecrã: a janela só abre fora do Docker.");
                } else {
                    Janela.abrir();
                    System.out.println("A janela abriu. O menu continua.");
                }
            } else if (opcao == 0) {
                Ficheiros.gravar();
                sair = true;
                System.out.println("Até à próxima.");
            } else {
                Teclado.outraVez("Opção desconhecida.");
            }
        }
        System.exit(0);
    }

    /**
     * Conta as reparações do técnico que ainda não estão entregues.
     *
     * @param t técnico a ver
     * @return quantas reparações tem atribuídas e ainda não entregues
     */
    public static int reparacoesEmCurso(Tecnico t) {
        int n = 0;
        for (int i = 0; i < reparacoes.size(); i++) {
            Reparacao r = reparacoes.get(i);
            if (r.getNomeTecnico() != null
                    && r.getNomeTecnico().equals(t.getNome())
                    && !r.getEstado().equals("entregue")) {
                n++;
            }
        }
        return n;
    }
}
