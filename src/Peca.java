import java.io.Serializable;

// FICHEIRO: Peca.java
// peca do stock. preco e quantidade. baixar nao deixa o stock negativo. aumentar soma.

public class Peca implements Serializable {
    private static final long serialVersionUID = 1L;

    private String nome;
    private double preco;
    private int quantidade;

    public Peca(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    // preco novo tem de ser maior que zero
    public boolean setPreco(double preco) {
        if (preco <= 0) {
            return false;
        }
        this.preco = preco;
        return true;
    }

    // tira pecas do stock. se a conta der negativa, nao mexe e devolve false
    public boolean baixar(int qtd) {
        if (qtd <= 0 || qtd > quantidade) {
            return false;
        }
        quantidade = quantidade - qtd;
        return true;
    }

    // soma pecas ao stock. quantidade a somar tem de ser maior que zero
    public boolean aumentar(int qtd) {
        if (qtd <= 0) {
            return false;
        }
        quantidade = quantidade + qtd;
        return true;
    }

    public String toString() {
        return nome + " (" + preco + " eur, stock " + quantidade + ")";
    }
}
