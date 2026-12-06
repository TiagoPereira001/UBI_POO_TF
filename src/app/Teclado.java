package app;

import modelo.Cliente;
import modelo.Pessoa;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Scanner;

/**
 * Tudo o que lemos do teclado passa por aqui.
 * Se a pessoa escrever 0 ou sair, cancela. No prazo é diferente:
 * aí o 0 conta como número.
 *
 * @author Tiago Bolota
 * @author Tiago Pereira
 * @version 1.0
 * @since 2026-12-03
 * @see Main
 */
public class Teclado {
    /** Leitor do teclado. Não é fechado, para o menu poder continuar. */
    private static Scanner scanner = new Scanner(System.in);

    /** Privado, porque só usamos os métodos static. */
    private Teclado() {
    }

    /**
     * Vê se o texto ficou vazio.
     *
     * @param texto o que foi escrito
     * @param motivo frase se estiver vazio
     * @return {@code motivo}, ou null se houver texto
     */
    public static String erroVazio(String texto, String motivo) {
        if (texto != null && !texto.equals("")) {
            return null;
        }
        return motivo;
    }

    /**
     * Vê se o preço está bem escrito e é maior que zero.
     *
     * @param texto preço, com ponto ou vírgula
     * @return a frase do erro, ou null se for maior que zero
     */
    public static String erroPreco(String texto) {
        // exceções: se não for um número, o Java lança NumberFormatException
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
    public static double numeroDecimal(String texto) {
        return Double.parseDouble(texto.trim().replace(',', '.'));
    }

    /**
     * Vê se a quantidade é um número inteiro maior que zero.
     *
     * @param texto um inteiro
     * @param motivo frase se não for maior que zero
     * @return a frase do erro, ou null se for maior que zero
     */
    public static String erroQuantidade(String texto, String motivo) {
        if (texto == null) {
            return "Tem de ser um número inteiro.";
        }
        try {
            if (Integer.parseInt(texto.trim()) > 0) {
                return null;
            }
        } catch (NumberFormatException e) {
            return "Tem de ser um número inteiro.";
        }
        return motivo;
    }

    /**
     * Vê se a data está bem escrita e não é do passado.
     *
     * @param texto data em dia-mês-ano
     * @return a frase do erro, ou null se for hoje ou depois
     */
    public static String erroData(String texto) {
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
     * Escreve o motivo e pede outra vez.
     *
     * @param motivo o que correu mal
     */
    static void outraVez(String motivo) {
        System.out.println(motivo + " Tenta outra vez.");
    }

    /**
     * Pede um nome válido.
     *
     * @param prompt pergunta no ecrã
     * @return o nome, ou null se for 0
     */
    static String lerNome(String prompt) {
        while (true) {
            String nome = lerLinha(prompt);
            if (nome == null) {
                return null;
            }
            String erro = Pessoa.erroNome(nome);
            if (erro == null) {
                return nome;
            }
            outraVez(erro);
        }
    }

    /**
     * Pede o NIF.
     *
     * @return o NIF de 9 dígitos, ou null se for 0
     */
    static String lerNif() {
        while (true) {
            String nif = lerLinha("NIF: ");
            if (nif == null) {
                return null;
            }
            String erro = Cliente.erroNif(nif);
            if (erro == null) {
                return nif;
            }
            outraVez(erro);
        }
    }

    /**
     * Pede um texto que não pode ficar vazio.
     *
     * @param prompt pergunta no ecrã
     * @param motivo frase se o texto vier vazio
     * @return o texto, ou null se for 0
     */
    static String lerObrigatorio(String prompt, String motivo) {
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
     * @return o preço maior que zero, ou null se for 0
     */
    static Double lerPreco(String prompt) {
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
     * Pede um stock ou uma quantidade maior que zero.
     *
     * @param prompt pergunta no ecrã
     * @return o número maior que zero, ou null se for 0
     */
    static Integer lerStock(String prompt) {
        while (true) {
            Integer qtd = lerInteiro(prompt);
            if (qtd == null) {
                return null;
            }
            if (qtd > 0) {
                return qtd;
            }
            outraVez("Tem de ser maior que zero.");
        }
    }

    /**
     * Pede um número de lista entre 1 e o tamanho.
     *
     * @param prompt pergunta no ecrã
     * @param tamanho tamanho da lista
     * @param motivo frase se o número não existir
     * @return a posição a começar em 1, ou null se for 0
     */
    static Integer lerIndice(String prompt, int tamanho, String motivo) {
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
     * @return a data limite, ou null se for 0
     */
    static String lerDataLimite() {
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

    /**
     * Pede o telemóvel.
     *
     * @return o telemóvel, ou null se for 0
     */
    static Long lerTelemovel() {
        while (true) {
            String texto = lerLinha("Telemóvel: ");
            if (texto == null) {
                return null;
            }
            String erro = Pessoa.erroTelemovel(texto);
            if (erro == null) {
                return Long.parseLong(texto);
            }
            outraVez(erro);
        }
    }

    /**
     * Lê a opção do menu principal.
     *
     * @return a opção do menu principal. 0 e sair fecham o programa
     */
    static int lerOpcaoMenu() {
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
     * Pede dias, horas ou minutos do prazo. O 0 conta; s ou sair voltam atrás.
     *
     * @param prompt pergunta no ecrã
     * @return o número, 0 incluído, ou null se a pessoa voltar
     */
    static Integer lerPrazo(String prompt) {
        while (true) {
            String texto = lerTexto(prompt);
            if (texto.equalsIgnoreCase("s") || texto.equalsIgnoreCase("sair")) {
                System.out.println("Voltaste atrás.");
                return null;
            }
            try {
                int valor = Integer.parseInt(texto);
                if (valor >= 0) {
                    return valor;
                }
            } catch (NumberFormatException e) {
                outraVez("Tem de ser um número inteiro.");
                continue;
            }
            outraVez("Tem de ser 0 ou mais.");
        }
    }

    /**
     * Pede um número inteiro.
     *
     * @param prompt pergunta no ecrã
     * @return o inteiro, ou null se for 0
     */
    static Integer lerInteiro(String prompt) {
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
     * @return o número, ou null se for 0
     */
    static Double lerDouble(String prompt) {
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

    /**
     * Lê uma linha; 0 ou sair voltam ao menu.
     *
     * @param prompt pergunta no ecrã
     * @return o texto, ou null se a pessoa escrever 0 ou sair
     */
    private static String lerLinha(String prompt) {
        String texto = lerTexto(prompt);
        if (texto.equals("0") || texto.equalsIgnoreCase("sair")) {
            System.out.println("Voltaste atrás.");
            return null;
        }
        return texto;
    }
}
