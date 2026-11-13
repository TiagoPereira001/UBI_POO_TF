// FICHEIRO: Peca.java
// peca do stock. preco e quantidade. ainda sem excecoes.

public class Peca {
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

    // tira pecas do stock. se nao chegar, nao mexe e devolve false
    public boolean baixar(int qtd) {
        if (qtd <= 0 || qtd > quantidade) {
            return false;
        }
        quantidade = quantidade - qtd;
        return true;
    }

    public String toString() {
        return nome + " (" + preco + " eur, stock " + quantidade + ")";
    }
}
