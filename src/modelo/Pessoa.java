package modelo;

import java.io.Serializable;

// classe abstrata: não se faz new Pessoa
/**
 * O que um cliente e um técnico têm em comum: o nome e o telemóvel.
 * É abstrata porque na oficina ninguém é só uma pessoa.
 * O {@link Cliente} e o {@link Tecnico} herdam daqui.
 *
 * @author Tiago Bolota
 * @author Tiago Pereira
 * @version 1.0
 * @since 2026-11-30
 * @see Cliente
 * @see Tecnico
 */
public abstract class Pessoa implements Serializable {
    /** Versão da classe nos ficheiros .dat. */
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
     * Vê se o nome está bem escrito.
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
     * Vê se o telemóvel tem 9 dígitos e não começa por zero.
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

    // protected: o Cliente pode usar porque herda da Pessoa
    /**
     * Diz se o texto tem só dígitos e o tamanho certo.
     * O {@link Cliente} usa-o no NIF.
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

    // método abstrato: não tem corpo, o Cliente e o Tecnico é que o escrevem
    /**
     * Devolve o tipo da pessoa (Cliente ou Técnico).
     *
     * @return tipo da pessoa
     */
    public abstract String getTipo();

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
