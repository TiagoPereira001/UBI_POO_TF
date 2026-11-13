// FICHEIRO: Cliente.java
// classe simples, so com os dados do cliente. ainda sem heranca.

public class Cliente {
    private String nome;
    private String telefone;

    public Cliente(String nome, String telefone) {
        this.nome = nome;
        this.telefone = telefone;
    }

    public String getNome() {
        return nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public String toString() {
        return nome + ", tel " + telefone;
    }
}
