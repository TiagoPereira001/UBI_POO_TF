package modelo;

import java.io.Serializable;

// FICHEIRO: Pessoa.java

// POO: CLASSE ABSTRATA
/**
 * Pessoa da oficina, com nome e telemóvel.
 * {@link Cliente} e {@link Tecnico} estendem esta classe e definem {@link #getTipo()}.
 *
 * @author Tiago Bolota
 * @author Tiago Pereira
 * @version 1.0
 * @since 2026-11-30
 * @see Cliente
 * @see Tecnico
 */
public abstract class Pessoa implements Serializable {
    /** Versão da classe gravada em ficheiro. */
    private static final long serialVersionUID = 1L;

    /** Nome da pessoa. */
    private String nome;
    /** Telemóvel com 9 dígitos. */
    private long telefone;

    /**
     * Cria a pessoa.
     *
     * @param nome nome da pessoa
     * @param telefone telemóvel de 9 dígitos
     * @see Cliente
     * @see Tecnico
     */
    public Pessoa(String nome, long telefone) {
        this.nome = nome;
        this.telefone = telefone;
    }

    /**
     * Devolve o nome.
     *
     * @return nome
     */
    public String getNome() {
        return nome;
    }

    /**
     * Devolve o telemóvel.
     *
     * @return telemóvel
     */
    public long getTelefone() {
        return telefone;
    }

    /**
     * Diz o erro do nome, ou null se servir.
     * Cliente e técnico usam a mesma regra.
     *
     * @param nome texto do nome
     * @return a frase do erro, ou null se o nome servir
     */
    public static String erroNome(String nome) {
        if (nome == null || nome.equals("")) {
            return "O nome só pode ter letras, espaços e hífen.";
        }
        boolean temLetra = false;
        for (int i = 0; i < nome.length(); i++) {
            char c = nome.charAt(i);
            if (Character.isLetter(c)) {
                temLetra = true;
            } else if (c != ' ' && c != '-') {
                return "O nome só pode ter letras, espaços e hífen.";
            }
        }
        if (!temLetra) {
            return "O nome só pode ter letras, espaços e hífen.";
        }
        return null;
    }

    /**
     * Diz o erro do telemóvel, ou null se servir.
     * Cliente e técnico usam a mesma regra.
     *
     * @param texto o que foi escrito
     * @return a frase do erro, ou null se forem 9 dígitos sem zero à esquerda
     */
    public static String erroTelemovel(String texto) {
        if (texto != null && digitosCertos(texto, 9) && texto.charAt(0) != '0') {
            return null;
        }
        return "O telemóvel só pode ter 9 números.";
    }

    /**
     * Diz se o texto tem só dígitos e o tamanho certo.
     * O {@link Cliente} usa este método por herdar de Pessoa.
     *
     * @param texto texto a ver
     * @param tamanho número de dígitos exigido
     * @return true se forem só dígitos e o tamanho bater certo
     */
    protected static boolean digitosCertos(String texto, int tamanho) {
        if (texto == null || texto.length() != tamanho) {
            return false;
        }
        for (int i = 0; i < texto.length(); i++) {
            if (!Character.isDigit(texto.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    // POO: METODO ABSTRATO
    /**
     * Devolve o tipo da pessoa (Cliente ou Técnico).
     *
     * @return tipo da pessoa
     */
    public abstract String getTipo();

    // POO: SOBREPOSICAO
    /**
     * Devolve a pessoa numa linha.
     *
     * @return texto com tipo, nome e telemóvel
     */
    @Override
    public String toString() {
        return getTipo() + ": " + nome + ", tel " + telefone;
    }
}
