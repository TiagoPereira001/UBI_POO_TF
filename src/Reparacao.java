import java.io.Serializable;

// FICHEIRO: Reparacao.java
// o cliente entra como nome, nao como objeto. o estado so pode ser um da lista.
// data limite no formato portugues, dia-mes-ano.

/**
 * Reparação de um aparelho.
 * <p>
 * O cliente entra como nome, não como objeto {@link Cliente}.
 * O estado só pode ser um de {@link #ESTADOS}. A data limite é dia-mês-ano.
 *
 * @author Tiago Bolota
 * @author Tiago Pereira
 * @version 1.0
 * @since 2026-11-23
 */
public class Reparacao implements Serializable {
    /** Marca da versão gravada. O campo da data entrou sem mudar este número. */
    private static final long serialVersionUID = 1L;

    /** Estados possíveis, por esta ordem. */
    public static final String[] ESTADOS = {
        "recebida",
        "em diagnóstico",
        "à espera de peça",
        "em reparação",
        "pronta",
        "entregue"
    };

    /** Aparelho e avaria, em texto livre. */
    private String aparelho;
    /** Nome do cliente, não o objeto. */
    private String nomeCliente;
    /** Um dos valores de {@link #ESTADOS}. */
    private String estado;
    /** Data limite, {@code dd-mm-aaaa}. */
    private String dataLimite;

    /**
     * Cria a reparação já recebida.
     *
     * @param aparelho aparelho e avaria
     * @param nomeCliente nome do cliente
     * @param dataLimite data limite em dia-mês-ano
     */
    public Reparacao(String aparelho, String nomeCliente, String dataLimite) {
        this.aparelho = aparelho;
        this.nomeCliente = nomeCliente;
        this.estado = ESTADOS[0];
        this.dataLimite = dataLimite;
    }

    /**
     * Devolve o aparelho e a avaria.
     *
     * @return o aparelho e a avaria
     */
    public String getAparelho() {
        return aparelho;
    }

    /**
     * Devolve o nome do cliente.
     *
     * @return o nome do cliente
     */
    public String getNomeCliente() {
        return nomeCliente;
    }

    /**
     * Devolve o estado atual.
     *
     * @return o estado atual
     */
    public String getEstado() {
        return estado;
    }

    /**
     * Devolve a data limite, ou {@code null} nas reparações antigas.
     *
     * @return a data limite, ou {@code null} nas reparações antigas
     */
    public String getDataLimite() {
        return dataLimite;
    }

    /**
     * Muda o estado se o texto for um dos {@link #ESTADOS}.
     *
     * @param estado estado novo
     * @return {@code false} se o estado não existir na lista
     */
    public boolean setEstado(String estado) {
        for (int i = 0; i < ESTADOS.length; i++) {
            if (ESTADOS[i].equals(estado)) {
                this.estado = estado;
                return true;
            }
        }
        return false;
    }

    /**
     * Devolve a reparação numa linha, com o estado e a data limite.
     *
     * @return a reparação numa linha, com o estado e a data limite
     */
    @Override
    public String toString() {
        String texto = aparelho + " de " + nomeCliente + " [" + estado + "]";
        if (dataLimite != null) {
            String data = dataLimite;
            if (data.matches("\\d{4}-\\d{2}-\\d{2}")) {
                data = data.substring(8) + "-" + data.substring(5, 7) + "-" + data.substring(0, 4);
            }
            texto = texto + ", data limite " + data;
        }
        return texto;
    }
}
