import java.io.Serializable;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

// FICHEIRO: Reparacao.java
// POO: INTERFACE (implements Custeavel) e SERIALIZACAO (implements Serializable)

/**
 * Reparação de um aparelho na oficina.
 * Implementa {@link Custeavel} (material mais horas vezes preço do técnico).
 *
 * @author Tiago Bolota
 * @author Tiago Pereira
 * @version 2.0
 * @since 2026-11-23
 * @see Custeavel
 * @see Peca
 * @see Tecnico
 */
public class Reparacao implements Serializable, Custeavel {
    /** Versão da classe gravada em ficheiro. */
    private static final long serialVersionUID = 2L;

    /** Estados possíveis, por ordem. */
    public static final String[] ESTADOS = {
        "recebida",
        "em diagnóstico",
        "à espera de peça",
        "em reparação",
        "pronta",
        "entregue"
    };

    /** Tipos de aparelho possíveis, por ordem. */
    public static final String[] TIPOS = {
        "Automóvel",
        "Mota",
        "Telemóvel",
        "Computador",
        "Eletrodoméstico",
        "Outro"
    };

    /** Aparelho e avaria. */
    private String aparelho;
    /** Tipo do aparelho. */
    private String tipoAparelho;
    /** Nome do cliente. */
    private String nomeCliente;
    /** Estado atual (um valor de {@link #ESTADOS}). */
    private String estado;
    /** Data limite (dd-mm-aaaa). */
    private String dataLimite;
    /** Orçamento em euros (0 se ainda não houver). */
    private double orcamento;
    /** True se o cliente autorizou o conserto. */
    private boolean autorizada;
    /** Data prevista de entrega (dd-mm-aaaa), ou null. */
    private String dataPrevista;
    /** Nome do técnico, ou null. */
    private String nomeTecnico;
    /** Preço por hora do técnico, copiado ao atribuir. */
    private double precoHora;
    /** Horas de mão de obra. */
    private double horas;
    /** Custo das peças usadas. */
    private double custoMaterial;
    /** Lista textual das peças usadas. */
    private ArrayList<String> pecasUsadas;

    // POO: SOBRECARGA (construtor com 3 argumentos chama o de 4 com this)
    /**
     * Cria a reparação já recebida, sem tipo de aparelho indicado.
     *
     * @param aparelho aparelho e avaria
     * @param nomeCliente nome do cliente
     * @param dataLimite data limite em dia-mês-ano
     * @see #Reparacao(String, String, String, String)
     */
    public Reparacao(String aparelho, String nomeCliente, String dataLimite) {
        this(aparelho, "não indicado", nomeCliente, dataLimite);
    }

    // POO: SOBRECARGA (construtor com 4 argumentos)
    /**
     * Cria a reparação já recebida, com o tipo de aparelho.
     *
     * @param aparelho aparelho e avaria
     * @param tipoAparelho tipo do aparelho
     * @param nomeCliente nome do cliente
     * @param dataLimite data limite em dia-mês-ano
     * @see #Reparacao(String, String, String)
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
     * Devolve a lista textual das peças usadas nesta reparação.
     *
     * @return linhas no formato {@code quantidade x nome}
     */
    public ArrayList<String> getPecasUsadas() {
        return pecasUsadas;
    }

    /**
     * Muda o estado se existir em {@link #ESTADOS}.
     *
     * @param estado estado novo
     * @return false se o estado não existir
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
     * Define o orçamento se for positivo.
     *
     * @param valor orçamento em euros
     * @return false se o valor não for positivo
     */
    public boolean definirOrcamento(double valor) {
        if (valor <= 0) {
            return false;
        }
        this.orcamento = valor;
        return true;
    }

    /**
     * Autoriza o conserto e calcula a data prevista.
     *
     * @param diasPrevistos dias até à entrega prevista
     * @return false se não houver orçamento ou os dias forem inválidos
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

    /** Marca a reparação como não autorizada. */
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

    // POO: SOBRECARGA (usa 1 unidade da peca)
    /**
     * Usa uma unidade da peça.
     *
     * @param p peça a usar
     * @return false se o stock não chegar
     * @see #usarPeca(Peca, int)
     */
    public boolean usarPeca(Peca p) {
        return usarPeca(p, 1);
    }

    // POO: SOBRECARGA (usa N unidades da peca)
    /**
     * Usa várias unidades da peça e soma ao custo do material.
     *
     * @param p peça a usar
     * @param quantidade quantidade a usar
     * @return false se a quantidade for inválida ou o stock não chegar
     * @see #usarPeca(Peca)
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
     * @param h horas a somar
     * @return false se as horas não forem positivas
     */
    public boolean adicionarHoras(double h) {
        if (h <= 0) {
            return false;
        }
        this.horas = this.horas + h;
        return true;
    }

    // POO: SOBREPOSICAO (implementa Custeavel.custo)
    /**
     * Devolve o custo total (material mais mão de obra).
     *
     * @return custo total
     */
    @Override
    public double custo() {
        return custoMaterial + horas * precoHora;
    }

    // POO: SOBREPOSICAO (redefine Object.toString)
    /**
     * Devolve a reparação numa linha.
     *
     * @return texto da reparação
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
