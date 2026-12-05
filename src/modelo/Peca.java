package modelo;

import java.io.Serializable;

// serialização: Serializable para poder ir para o ficheiro
/**
 * Uma peça do stock. O preço e a quantidade só mudam pelos métodos daqui,
 * que não deixam pôr valores errados.
 *
 * @author Tiago Bolota
 * @author Tiago Pereira
 * @version 1.0
 * @since 2026-11-23
 * @see PedidoPeca
 */
public class Peca implements Serializable {
    /** Versão da classe nos ficheiros .dat. */
    private static final long serialVersionUID = 1L;

    // encapsulamento: tudo private, só muda pelos métodos que validam
    /** Nome da peça. */
    private String nome;
    /** Preço em euros. */
    private double preco;
    /** Quantidade em stock. */
    private int quantidade;
    /** Unidades já usadas em reparações. Ficheiros antigos abrem a 0. */
    private int vezesUsada;

    /**
     * Cria uma peça.
     *
     * @param nome nome da peça
     * @param preco preço maior que zero
     * @param quantidade stock inicial maior que zero
     * @see PedidoPeca
     */
    public Peca(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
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
     * Devolve o preço.
     *
     * @return preço
     */
    public double getPreco() {
        return preco;
    }

    /**
     * Devolve a quantidade em stock.
     *
     * @return quantidade em stock
     */
    public int getQuantidade() {
        return quantidade;
    }

    /**
     * Devolve quantas unidades já saíram para reparações.
     *
     * @return unidades usadas
     */
    public int getVezesUsada() {
        return vezesUsada;
    }

    /**
     * Soma unidades acabadas de usar numa reparação.
     *
     * @param quantidade unidades a somar
     */
    public void contarUso(int quantidade) {
        if (quantidade > 0) {
            vezesUsada = vezesUsada + quantidade;
        }
    }

    /**
     * Muda o preço se for maior que zero.
     *
     * @param preco preço novo
     * @return true se o preço foi aceite
     */
    public boolean setPreco(double preco) {
        if (preco <= 0) {
            return false;
        }
        this.preco = preco;
        return true;
    }

    /**
     * Baixa o stock sem o deixar negativo.
     *
     * @param qtd quantidade a baixar
     * @return false se a quantidade for inválida ou o stock não chegar
     */
    public boolean baixar(int qtd) {
        if (qtd <= 0 || qtd > quantidade) {
            return false;
        }
        quantidade = quantidade - qtd;
        return true;
    }

    /**
     * Soma peças ao stock.
     *
     * @param qtd quantidade a somar
     * @return false se a quantidade não for positiva
     */
    public boolean aumentar(int qtd) {
        if (qtd <= 0) {
            return false;
        }
        quantidade = quantidade + qtd;
        return true;
    }

    /**
     * Devolve a peça numa linha.
     *
     * @return texto com nome, preço e stock
     */
    @Override
    public String toString() {
        return nome + " (" + preco + " eur, stock " + quantidade + ")";
    }
}
