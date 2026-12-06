package app;

import java.util.Locale;
import modelo.Peca;
import modelo.Reparacao;
import persistencia.Ficheiros;

/**
 * As opções 4 a 6 e 16 do menu. A 6 abre um submenu com tudo o que
 * se faz a uma reparação.
 *
 * @author Tiago Bolota
 * @author Tiago Pereira
 * @version 1.0
 * @since 2026-12-03
 * @see Main
 * @see Reparacao
 */
public class MenuReparacoes {
    /** Privado, porque só usamos os métodos static. */
    private MenuReparacoes() {
    }

    /** Pede aparelho, tipo da lista, cliente da lista e data limite. O 0 volta ao menu. */
    static void adicionar() {
        if (Main.clientes.isEmpty()) {
            System.out.println("Ainda não há clientes. Adiciona um na opção 1.");
            return;
        }
        System.out.println("0. Voltar");
        String aparelho = Teclado.lerObrigatorio("Aparelho e avaria: ", "O aparelho não pode ficar vazio.");
        if (aparelho == null) {
            return;
        }
        System.out.println("Tipos de aparelho:");
        for (int i = 0; i < Reparacao.TIPOS.length; i++) {
            System.out.println((i + 1) + ". " + Reparacao.TIPOS[i]);
        }
        System.out.println("0. Voltar");
        Integer tipoNum = Teclado.lerIndice("Tipo: ", Reparacao.TIPOS.length, "Esse tipo não existe.");
        if (tipoNum == null) {
            return;
        }
        String tipo = Reparacao.TIPOS[tipoNum - 1];
        MenuClientes.listar();
        System.out.println("0. Voltar");
        Integer numCliente = Teclado.lerIndice("Número do cliente: ", Main.clientes.size(), "Esse número não existe.");
        if (numCliente == null) {
            return;
        }
        String nomeCliente = Main.clientes.get(numCliente - 1).getNome();
        String dataLimite = Teclado.lerDataLimite();
        if (dataLimite == null) {
            return;
        }
        Main.reparacoes.add(new Reparacao(aparelho, tipo, nomeCliente, dataLimite));
        System.out.println("Reparação adicionada, estado recebida, data limite " + dataLimite + ".");
        Ficheiros.gravar();
    }

    /** Escreve as reparações, com o número do ecrã. */
    static void listar() {
        if (Main.reparacoes.isEmpty()) {
            System.out.println("Ainda não há reparações.");
            return;
        }
        for (int i = 0; i < Main.reparacoes.size(); i++) {
            System.out.println((i + 1) + ". " + Main.reparacoes.get(i));
        }
    }

    /** Apaga uma reparação. O stock das peças já usadas não volta. O 0 volta ao menu. */
    static void apagar() {
        if (Main.reparacoes.isEmpty()) {
            System.out.println("Ainda não há reparações.");
            return;
        }
        listar();
        System.out.println("0. Voltar");
        Integer numero = Teclado.lerIndice("Número da reparação a apagar: ", Main.reparacoes.size(), "Esse número não existe.");
        if (numero == null) {
            return;
        }
        Main.reparacoes.remove(numero - 1);
        System.out.println("Reparação apagada.");
        Ficheiros.gravar();
    }

    /** Na reparação escolhida, trata orçamento, autorização, técnico, peças, horas e estado. Fica no submenu até 0. */
    static void gerir() {
        if (Main.reparacoes.isEmpty()) {
            System.out.println("Ainda não há reparações. Usa a opção 4.");
            return;
        }
        listar();
        System.out.println("0. Voltar");
        Integer numero = Teclado.lerIndice("Número da reparação: ", Main.reparacoes.size(), "Esse número não existe.");
        if (numero == null) {
            return;
        }
        Reparacao r = Main.reparacoes.get(numero - 1);
        while (true) {
            System.out.println(r);
            System.out.println("1. Definir orçamento");
            System.out.println("2. Autorizar (prazo previsto)");
            System.out.println("3. Recusar");
            System.out.println("4. Atribuir técnico");
            System.out.println("5. Usar peça");
            System.out.println("6. Registar horas");
            System.out.println("7. Mudar estado");
            System.out.println("8. Ver custo");
            System.out.println("0. Voltar");
            Integer opcao = Teclado.lerInteiro("Opção: ");
            if (opcao == null) {
                return;
            }
            if (opcao == 1) {
                definirOrcamento(r);
            } else if (opcao == 2) {
                autorizar(r);
            } else if (opcao == 3) {
                recusar(r);
            } else if (opcao == 4) {
                atribuirTecnico(r);
            } else if (opcao == 5) {
                usarPeca(r);
            } else if (opcao == 6) {
                registarHoras(r);
            } else if (opcao == 7) {
                mudarEstado(r);
            } else if (opcao == 8) {
                verCusto(r);
            } else {
                Teclado.outraVez("Opção desconhecida.");
            }
        }
    }

    /**
     * Pede o orçamento da reparação.
     *
     * @param r reparação a alterar
     */
    private static void definirOrcamento(Reparacao r) {
        Double valor = Teclado.lerPreco("Orçamento: ");
        if (valor == null) {
            return;
        }
        if (!r.definirOrcamento(valor)) {
            Teclado.outraVez("O orçamento tem de ser maior que zero.");
            return;
        }
        Ficheiros.gravar();
    }

    /**
     * Pede o prazo em dias, horas e minutos e autoriza.
     *
     * @param r reparação a alterar
     */
    private static void autorizar(Reparacao r) {
        if (r.getOrcamento() <= 0) {
            System.out.println("Primeiro define o orçamento (opção 1).");
            return;
        }
        while (true) {
            Integer dias = Teclado.lerPrazo("Dias (0 ou mais, s para voltar): ");
            if (dias == null) {
                return;
            }
            Integer horas = Teclado.lerPrazo("Horas (0 ou mais, s para voltar): ");
            if (horas == null) {
                return;
            }
            Integer minutos = Teclado.lerPrazo("Minutos (0 ou mais, s para voltar): ");
            if (minutos == null) {
                return;
            }
            if (dias == 0 && horas == 0 && minutos == 0) {
                System.out.println("O prazo não pode ser 0 dias, 0 horas e 0 minutos.");
                continue;
            }
            if (r.autorizar(dias, horas, minutos)) {
                Ficheiros.gravar();
                return;
            }
            Teclado.outraVez("Não foi possível autorizar.");
        }
    }

    /**
     * Marca a reparação como não autorizada.
     *
     * @param r reparação a alterar
     */
    private static void recusar(Reparacao r) {
        r.recusar();
        Ficheiros.gravar();
    }

    /**
     * Atribui um técnico da lista à reparação.
     *
     * @param r reparação a alterar
     */
    private static void atribuirTecnico(Reparacao r) {
        if (Main.tecnicos.isEmpty()) {
            System.out.println("Ainda não há técnicos. Adiciona um na opção 7.");
            return;
        }
        MenuTecnicos.listar();
        System.out.println("0. Voltar");
        Integer numTec = Teclado.lerIndice("Número do técnico: ", Main.tecnicos.size(), "Esse número não existe.");
        if (numTec == null) {
            return;
        }
        r.atribuirTecnico(Main.tecnicos.get(numTec - 1));
        Ficheiros.gravar();
    }

    /**
     * Usa uma peça do stock na reparação.
     *
     * @param r reparação a alterar
     */
    private static void usarPeca(Reparacao r) {
        if (!r.isAutorizada()) {
            System.out.println("Primeiro autoriza a reparação (opção 2).");
            return;
        }
        if (Main.pecas.isEmpty()) {
            System.out.println("Ainda não há peças. Adiciona uma na opção 9.");
            return;
        }
        MenuPecas.listar();
        System.out.println("0. Voltar");
        Integer numPeca = Teclado.lerIndice("Número da peça: ", Main.pecas.size(), "Esse número não existe.");
        if (numPeca == null) {
            return;
        }
        Peca peca = Main.pecas.get(numPeca - 1);
        boolean feito = false;
        while (!feito) {
            Integer qtd = Teclado.lerInteiro("Quantidade: ");
            if (qtd == null) {
                break;
            }
            if (qtd <= 0) {
                Teclado.outraVez("A quantidade tem de ser maior que zero.");
                continue;
            }
            if (!r.usarPeca(peca, qtd)) {
                Teclado.outraVez("Stock insuficiente. Podes fazer um pedido na opção 12 (Pedidos a fornecedores).");
                continue;
            }
            System.out.println("Peça usada. Material: "
                + String.format(Locale.US, "%.2f", r.getCustoMaterial()) + " eur.");
            feito = true;
        }
        if (feito) {
            Ficheiros.gravar();
        }
    }

    /**
     * Soma horas de mão de obra à reparação.
     *
     * @param r reparação a alterar
     */
    private static void registarHoras(Reparacao r) {
        if (!r.isAutorizada()) {
            System.out.println("Primeiro autoriza a reparação (opção 2).");
            return;
        }
        boolean feito = false;
        while (!feito) {
            Double h = Teclado.lerDouble("Horas: ");
            if (h == null) {
                break;
            }
            if (r.adicionarHoras(h)) {
                System.out.println("Horas registadas. Total: "
                    + String.format(Locale.US, "%.1f", r.getHoras()) + " h.");
                feito = true;
            } else {
                Teclado.outraVez("As horas têm de ser maiores que zero.");
            }
        }
        if (feito) {
            Ficheiros.gravar();
        }
    }

    /**
     * Muda o estado da reparação já escolhida.
     *
     * @param r reparação a alterar
     */
    private static void mudarEstado(Reparacao r) {
        System.out.println("Estados:");
        for (int i = 0; i < Reparacao.ESTADOS.length; i++) {
            System.out.println((i + 1) + ". " + Reparacao.ESTADOS[i]);
        }
        System.out.println("0. Voltar");
        Integer escolha = Teclado.lerIndice("Novo estado: ", Reparacao.ESTADOS.length, "Esse estado não existe.");
        if (escolha == null) {
            return;
        }
        r.setEstado(Reparacao.ESTADOS[escolha - 1]);
        System.out.println(r);
        Ficheiros.gravar();
    }

    /**
     * Mostra o detalhe do custo da reparação.
     *
     * @param r reparação a ver
     */
    private static void verCusto(Reparacao r) {
        System.out.println(r.detalheCusto());
    }
}
