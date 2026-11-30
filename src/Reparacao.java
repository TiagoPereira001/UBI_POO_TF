import java.io.Serializable;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

// FICHEIRO: Reparacao.java
// o cliente entra como nome, nao como objeto. o estado so pode ser um da lista.
// data limite no formato portugues, dia-mes-ano. orcamento, autorizacao, tecnico e custo.

/**
 * Reparação de um aparelho.
 * <p>
 * O cliente entra como nome, não como objeto {@link Cliente}.
 * O estado só pode ser um de {@link #ESTADOS}. Implementa {@link Custeavel}:
 * o custo é o material mais as horas vezes o preço do técnico.
 *
 * @author Tiago Bolota
 * @author Tiago Pereira
 * @version 2.0
 * @since 2026-11-23
 */
public class Reparacao implements Serializable, Custeavel {
    /** Marca da versão gravada. Mudou para 2 com orçamento, técnico e peças. */
    private static final long serialVersionUID = 2L;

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
    /** Tipo do aparelho. */
    private String tipoAparelho;
    /** Nome do cliente, não o objeto. */
    private String nomeCliente;
    /** Um dos valores de {@link #ESTADOS}. */
    private String estado;
    /** Data limite, {@code dd-mm-aaaa}. */
    private String dataLimite;
    /** Orçamento em euros. Zero = ainda sem orçamento. */
    private double orcamento;
    /** {@code true} se o cliente autorizou o conserto. */
    private boolean autorizada;
    /** Data prevista de entrega, {@code dd-mm-aaaa}, ou {@code null}. */
    private String dataPrevista;
    /** Nome do técnico, ou {@code null} se ainda não houver. */
    private String nomeTecnico;
    /** Preço por hora do técnico, copiado ao atribuir. */
    private double precoHora;
    /** Horas de mão de obra. */
    private double horas;
    /** Custo das peças usadas. */
    private double custoMaterial;
    /** Peças usadas, por exemplo {@code 2 x Resistencia}. */
    private ArrayList<String> pecasUsadas;

    /**
     * Cria a reparação já recebida, sem tipo de aparelho indicado.
     *
     * @param aparelho aparelho e avaria
     * @param nomeCliente nome do cliente
     * @param dataLimite data limite em dia-mês-ano
     */
    public Reparacao(String aparelho, String nomeCliente, String dataLimite) {
        this(aparelho, "não indicado", nomeCliente, dataLimite);
    }

    /**
     * Cria a reparação já recebida, com o tipo de aparelho.
     *
     * @param aparelho aparelho e avaria
     * @param tipoAparelho tipo do aparelho
     * @param nomeCliente nome do cliente
     * @param dataLimite data limite em dia-mês-ano
     */
    public Reparacao(String aparelho, String tipoAparelho, String nomeCliente, String dataLimite) {
        this.aparelho = aparelho;
        this.tipoAparelho = tipoAparelho;
        this.nomeCliente = nomeCliente;
        this.estado = ESTADOS[0];
        this.dataLimite = dataLimite;
        this.orcamento = 0;
        this.autorizada = false;
        this.dataPrevista = null;
        this.nomeTecnico = null;
        this.precoHora = 0;
        this.horas = 0;
        this.custoMaterial = 0;
        this.pecasUsadas = new ArrayList<String>();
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
     * Devolve o tipo do aparelho.
     *
     * @return o tipo do aparelho
     */
    public String getTipoAparelho() {
        return tipoAparelho;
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
     * Devolve o orçamento. Zero se ainda não houver.
     *
     * @return o orçamento
     */
    public double getOrcamento() {
        return orcamento;
    }

    /**
     * Diz se a reparação está autorizada.
     *
     * @return {@code true} se estiver autorizada
     */
    public boolean isAutorizada() {
        return autorizada;
    }

    /**
     * Devolve a data prevista, ou {@code null}.
     *
     * @return a data prevista, ou {@code null}
     */
    public String getDataPrevista() {
        return dataPrevista;
    }

    /**
     * Devolve o nome do técnico, ou {@code null}.
     *
     * @return o nome do técnico, ou {@code null}
     */
    public String getNomeTecnico() {
        return nomeTecnico;
    }

    /**
     * Devolve as horas registadas.
     *
     * @return as horas registadas
     */
    public double getHoras() {
        return horas;
    }

    /**
     * Devolve o custo do material.
     *
     * @return o custo do material
     */
    public double getCustoMaterial() {
        return custoMaterial;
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
     * Define o orçamento se for maior que zero.
     *
     * @param valor orçamento em euros
     * @return {@code false} se o valor não for maior que zero
     */
    public boolean definirOrcamento(double valor) {
        if (valor <= 0) {
            return false;
        }
        this.orcamento = valor;
        return true;
    }

    /**
     * Autoriza o conserto se já houver orçamento. A data prevista é hoje mais os dias.
     *
     * @param diasPrevistos dias até à entrega prevista
     * @return {@code false} se ainda não houver orçamento ou se os dias não forem maiores que zero
     */
    public boolean autorizar(int diasPrevistos) {
        if (orcamento <= 0 || diasPrevistos <= 0) {
            return false;
        }
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        this.dataPrevista = LocalDate.now().plusDays(diasPrevistos).format(formato);
        this.autorizada = true;
        return true;
    }

    /**
     * Marca a reparação como não autorizada.
     */
    public void recusar() {
        this.autorizada = false;
    }

    /**
     * Atribui o técnico e copia o preço por hora.
     *
     * @param t técnico a atribuir
     */
    public void atribuirTecnico(Tecnico t) {
        this.nomeTecnico = t.getNome();
        this.precoHora = t.getPrecoHora();
    }

    /**
     * Usa uma unidade da peça no stock.
     *
     * @param p peça a usar
     * @return {@code false} se o stock não chegar
     */
    public boolean usarPeca(Peca p) {
        return usarPeca(p, 1);
    }

    /**
     * Usa várias unidades da peça. Baixa o stock e soma ao custo do material.
     *
     * @param p peça a usar
     * @param quantidade quantidade a usar
     * @return {@code false} se a quantidade for inválida ou o stock não chegar
     */
    public boolean usarPeca(Peca p, int quantidade) {
        if (!p.baixar(quantidade)) {
            return false;
        }
        this.custoMaterial = this.custoMaterial + p.getPreco() * quantidade;
        this.pecasUsadas.add(quantidade + " x " + p.getNome());
        return true;
    }

    /**
     * Soma horas de mão de obra.
     *
     * @param h horas a somar, maior que zero
     * @return {@code false} se as horas não forem maiores que zero
     */
    public boolean adicionarHoras(double h) {
        if (h <= 0) {
            return false;
        }
        this.horas = this.horas + h;
        return true;
    }

    /**
     * Devolve o custo total: material mais horas vezes o preço do técnico.
     *
     * @return o custo total
     */
    @Override
    public double custo() {
        return custoMaterial + horas * precoHora;
    }

    /**
     * Devolve a reparação numa linha, com tipo, técnico, orçamento e custo quando existirem.
     *
     * @return a reparação numa linha
     */
    @Override
    public String toString() {
        String texto = aparelho + " (" + tipoAparelho + ") de " + nomeCliente + " [" + estado + "]";
        if (dataLimite != null) {
            String data = dataLimite;
            if (data.matches("\\d{4}-\\d{2}-\\d{2}")) {
                data = data.substring(8) + "-" + data.substring(5, 7) + "-" + data.substring(0, 4);
            }
            texto = texto + ", data limite " + data;
        }
        if (nomeTecnico != null) {
            texto = texto + ", técnico " + nomeTecnico;
        }
        if (orcamento > 0) {
            texto = texto + ", orçamento " + String.format("%.2f", orcamento) + " eur";
            if (autorizada) {
                texto = texto + ", autorizada";
                if (dataPrevista != null) {
                    texto = texto + ", prevista " + dataPrevista;
                }
            } else {
                texto = texto + ", não autorizada";
            }
        }
        if (custo() > 0) {
            texto = texto + ", custo " + custoEmEuros();
        }
        return texto;
    }
}
