import java.io.Serializable;

// FICHEIRO: Reparacao.java
// o cliente entra como nome, nao como objeto. o estado so pode ser um da lista.

public class Reparacao implements Serializable {
    private static final long serialVersionUID = 1L;

    public static final String[] ESTADOS = {
        "recebida",
        "em diagnóstico",
        "à espera de peça",
        "em reparação",
        "pronta",
        "entregue"
    };

    private String aparelho;
    private String nomeCliente;
    private String estado;

    public Reparacao(String aparelho, String nomeCliente) {
        this.aparelho = aparelho;
        this.nomeCliente = nomeCliente;
        this.estado = ESTADOS[0];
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

    public boolean setEstado(String estado) {
        for (int i = 0; i < ESTADOS.length; i++) {
            if (ESTADOS[i].equals(estado)) {
                this.estado = estado;
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return aparelho + " de " + nomeCliente + " [" + estado + "]";
    }
}
