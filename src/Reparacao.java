// FICHEIRO: Reparacao.java
// uma reparacao, por agora so texto. o cliente entra como nome, nao como objeto.

public class Reparacao {
    private String aparelho;
    private String nomeCliente;
    private String estado;

    public Reparacao(String aparelho, String nomeCliente) {
        this.aparelho = aparelho;
        this.nomeCliente = nomeCliente;
        this.estado = "recebida";
    }

    public String getAparelho() {
        return aparelho;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String toString() {
        return aparelho + " de " + nomeCliente + " [" + estado + "]";
    }
}
