import java.io.Serializable;

// FICHEIRO: Cliente.java
// nome, telemovel, nif e morada. a verificacao do que se escreve esta no Main.

public class Cliente implements Serializable {
    private static final long serialVersionUID = 2L;

    private String nome;
    private long telefone;
    private String nif;
    private String morada;

    public Cliente(String nome, long telefone, String nif, String morada) {
        this.nome = nome;
        this.telefone = telefone;
        this.nif = nif;
        this.morada = morada;
    }

    public String getNome() {
        return nome;
    }

    public long getTelefone() {
        return telefone;
    }

    public String getNif() {
        return nif;
    }

    public String getMorada() {
        return morada;
    }

    public String toString() {
        return nome + ", tel " + telefone + ", nif " + nif + ", " + morada;
    }
}
