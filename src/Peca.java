import java.io.Serializable;

// FICHEIRO: Peca.java
// peca do stock. preco e quantidade. baixar nao deixa o stock negativo. aumentar soma.

/**
 * Peça do stock da oficina.
 * <p>
 * O preço e a quantidade só mudam nos métodos desta classe.
 * {@link #baixar(int)} não deixa o stock negativo.
 *
 * @author Tiago Bolota
 * @author Tiago Pereira
 * @version 1.0
 * @since 2026-11-23
 */
public class Peca implements Serializable {
    /** Marca da versão gravada. */
    private static final long serialVersionUID = 1L;

    /** Nome da peça. */
    private String nome;
    /** Preço em euros, maior que zero. */
    private double preco;
    /** Quantidade em stock. */
    private int quantidade;

    /**
     * Cria a peça.
     *
     * @param nome nome da peça
     * @param preco preço maior que zero
     * @param quantidade stock inicial maior que zero
     */
    public Peca(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    /**
     * Devolve o nome.
     *
     * @return o nome
     */
    public String getNome() {
        return nome;
    }

    /**
     * Devolve o preço.
     *
     * @return o preço
     */
    public double getPreco() {
        return preco;
    }

    /**
     * Devolve a quantidade em stock.
     *
     * @return a quantidade em stock
     */
    public int getQuantidade() {
        return quantidade;
    }

    /**
     * Muda o preço se for maior que zero.
     *
     * @param preco preço novo
     * @return {@code true} se o preço foi aceite
     */
    public boolean setPreco(double preco) {
        if (preco <= 0) {
            return false;
        }
        this.preco = preco;
        return true;
    }

    /**
     * Tira peças do stock. Se a conta ficar negativa, não mexe.
     *
     * @param qtd quantidade a baixar
     * @return {@code false} se a quantidade for inválida ou o stock não chegar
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
     * @param qtd quantidade a somar, maior que zero
     * @return {@code false} se a quantidade não for maior que zero
     */
    public boolean aumentar(int qtd) {
        if (qtd <= 0) {
            return false;
        }
        quantidade = quantidade + qtd;
        return true;
    }

    /**
     * Devolve a peça numa linha, com preço e stock.
     *
     * @return a peça numa linha, com preço e stock
     */
    @Override
    public String toString() {
        return nome + " (" + preco + " eur, stock " + quantidade + ")";
    }
}
