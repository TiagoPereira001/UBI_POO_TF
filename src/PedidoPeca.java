import java.io.Serializable;

// FICHEIRO: PedidoPeca.java
// pedido a um fornecedor. ao receber, aumenta o stock da peca.

/**
 * Pedido de peças a um fornecedor.
 * <p>
 * Implementa {@link Custeavel}. Ao receber, aumenta o stock da
 * {@link Peca} indicada e marca o pedido como recebido.
 *
 * @author Tiago Bolota
 * @author Tiago Pereira
 * @version 1.0
 * @since 2026-11-30
 */
public class PedidoPeca implements Serializable, Custeavel {
    /** Marca da versão gravada. */
    private static final long serialVersionUID = 1L;

    /** Nome da peça pedida. */
    private String nomePeca;
    /** Quantidade pedida. */
    private int quantidade;
    /** Nome do fornecedor. */
    private String fornecedor;
    /** Preço unitário em euros. */
    private double precoUnitario;
    /** {@code true} depois de {@link #receber(Peca)}. */
    private boolean recebido;

    /**
     * Cria o pedido ainda por receber.
     *
     * @param nomePeca nome da peça
     * @param quantidade quantidade pedida
     * @param fornecedor nome do fornecedor
     * @param precoUnitario preço unitário maior que zero
     */
    public PedidoPeca(String nomePeca, int quantidade, String fornecedor, double precoUnitario) {
        this.nomePeca = nomePeca;
        this.quantidade = quantidade;
        this.fornecedor = fornecedor;
        this.precoUnitario = precoUnitario;
        this.recebido = false;
    }

    /**
     * Devolve o nome da peça pedida.
     *
     * @return o nome da peça pedida
     */
    public String getNomePeca() {
        return nomePeca;
    }

    /**
     * Devolve a quantidade pedida.
     *
     * @return a quantidade pedida
     */
    public int getQuantidade() {
        return quantidade;
    }

    /**
     * Devolve o fornecedor.
     *
     * @return o fornecedor
     */
    public String getFornecedor() {
        return fornecedor;
    }

    /**
     * Devolve o preço unitário.
     *
     * @return o preço unitário
     */
    public double getPrecoUnitario() {
        return precoUnitario;
    }

    /**
     * Diz se o pedido já foi recebido.
     *
     * @return {@code true} se já foi recebido
     */
    public boolean isRecebido() {
        return recebido;
    }

    /**
     * Recebe o pedido e aumenta o stock da peça. Não deixa receber duas vezes.
     *
     * @param p peça do stock a aumentar
     * @return {@code false} se já estava recebido ou se a quantidade não servir
     */
    public boolean receber(Peca p) {
        if (recebido) {
            return false;
        }
        if (!p.aumentar(quantidade)) {
            return false;
        }
        recebido = true;
        return true;
    }

    /**
     * Devolve o custo do pedido, quantidade vezes o preço unitário.
     *
     * @return o custo do pedido
     */
    @Override
    public double custo() {
        return quantidade * precoUnitario;
    }

    /**
     * Devolve o pedido numa linha.
     *
     * @return o pedido numa linha
     */
    @Override
    public String toString() {
        String texto = quantidade + " x " + nomePeca + " a " + fornecedor
            + " (" + custoEmEuros() + ")";
        if (recebido) {
            texto = texto + ", recebido";
        } else {
            texto = texto + ", por receber";
        }
        return texto;
    }
}
