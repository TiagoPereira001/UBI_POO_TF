package modelo;

import java.io.Serializable;

// FICHEIRO: PedidoPeca.java

// POO: INTERFACE (implements Custeavel)
/**
 * Pedido de peças a um fornecedor.
 * Implementa {@link Custeavel} e aumenta o stock da {@link Peca} ao receber.
 *
 * @author Tiago Bolota
 * @author Tiago Pereira
 * @version 1.0
 * @since 2026-11-30
 * @see Custeavel
 * @see Peca
 */
public class PedidoPeca implements Serializable, Custeavel {
    /** Versão da classe gravada em ficheiro. */
    private static final long serialVersionUID = 1L;

    /** Nome da peça pedida. */
    private String nomePeca;
    /** Quantidade pedida. */
    private int quantidade;
    /** Nome do fornecedor. */
    private String fornecedor;
    /** Preço unitário em euros. */
    private double precoUnitario;
    /** True depois de recebido. */
    private boolean recebido;

    /**
     * Cria um pedido ainda por receber.
     *
     * @param nomePeca nome da peça
     * @param quantidade quantidade pedida
     * @param fornecedor nome do fornecedor
     * @param precoUnitario preço unitário
     * @see Peca
     * @see Custeavel
     */
    public PedidoPeca(String nomePeca, int quantidade, String fornecedor, double precoUnitario) {
        this.nomePeca = nomePeca;
        this.quantidade = quantidade;
        this.fornecedor = fornecedor;
        this.precoUnitario = precoUnitario;
        this.recebido = false;
    }

    /**
     * Devolve o nome da peça.
     *
     * @return nome da peça
     */
    public String getNomePeca() {
        return nomePeca;
    }

    /**
     * Devolve a quantidade pedida.
     *
     * @return quantidade
     */
    public int getQuantidade() {
        return quantidade;
    }

    /**
     * Devolve o fornecedor.
     *
     * @return fornecedor
     */
    public String getFornecedor() {
        return fornecedor;
    }

    /**
     * Devolve o preço unitário.
     *
     * @return preço unitário
     */
    public double getPrecoUnitario() {
        return precoUnitario;
    }

    /**
     * Diz se o pedido já foi recebido.
     *
     * @return true se já foi recebido
     */
    public boolean isRecebido() {
        return recebido;
    }

    /**
     * Recebe o pedido e aumenta o stock da peça uma só vez.
     *
     * @param p peça a atualizar
     * @return false se já estava recebido ou a quantidade falhar
     * @see Peca#aumentar(int)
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

    // POO: SOBREPOSICAO
    /**
     * Devolve o custo do pedido.
     *
     * @return quantidade vezes preço unitário
     * @see Custeavel#custo()
     */
    @Override
    public double custo() {
        return quantidade * precoUnitario;
    }

    // POO: SOBREPOSICAO
    /**
     * Devolve o pedido numa linha.
     *
     * @return texto do pedido
     * @see Custeavel#custoEmEuros()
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
