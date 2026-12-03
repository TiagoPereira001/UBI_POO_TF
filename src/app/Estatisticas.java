package app;

import modelo.Peca;
import modelo.Reparacao;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Locale;

// FICHEIRO: Estatisticas.java
// MENU: opcao 13 (pecas, volume de clientes, faturacao e estados)

/**
 * Textos das estatísticas do enunciado (§1) aplicadas ao tema 8.
 *
 * @author Tiago Bolota
 * @author Tiago Pereira
 * @version 1.0
 * @since 2026-12-03
 * @see Main
 * @see Reparacao
 */
public class Estatisticas {
    /** Esta classe só tem métodos estáticos. */
    private Estatisticas() {
    }

    /**
     * Texto das estatísticas do enunciado (§1) aplicadas ao tema 8:
     * peças mais/menos usadas, clientes com maior volume e faturação
     * por dia, semana e mês (pela data limite da reparação), mais
     * a contagem de reparações por estado.
     *
     * @return relatório pronto a mostrar na consola ou na janela
     */
    public static String textoEstatisticas() {
        StringBuilder texto = new StringBuilder();
        texto.append("=== Estatísticas ===\n\n");
        texto.append(textoPecasMaisMenosUsadas());
        texto.append("\n");
        texto.append(textoClientesMaiorVolume());
        texto.append("\n");
        texto.append(textoFaturacaoPeriodos());
        texto.append("\n");
        texto.append(textoReparacoesPorEstado());
        return texto.toString();
    }

    /**
     * Peças mais e menos usadas nas reparações (produtos do §1).
     *
     * @return texto da secção
     */
    public static String textoPecasMaisMenosUsadas() {
        StringBuilder texto = new StringBuilder();
        texto.append("Peças mais e menos usadas\n");
        if (Main.pecas.isEmpty()) {
            texto.append("Ainda não há peças usadas nas reparações.\n");
            return texto.toString();
        }
        Peca[] ordem = new Peca[Main.pecas.size()];
        for (int i = 0; i < Main.pecas.size(); i++) {
            ordem[i] = Main.pecas.get(i);
        }
        ordenarPecas(ordem);
        texto.append("Mais usadas:\n");
        boolean algumaUsada = false;
        for (int i = ordem.length - 1; i >= 0; i--) {
            if (ordem[i].getVezesUsada() > 0) {
                texto.append("- ").append(ordem[i].getNome()).append(": ")
                    .append(ordem[i].getVezesUsada()).append("\n");
                algumaUsada = true;
            }
        }
        if (!algumaUsada) {
            texto.append("(nenhuma peça usada ainda)\n");
        }
        texto.append("Menos usadas (incluindo zero):\n");
        for (int i = 0; i < ordem.length; i++) {
            texto.append("- ").append(ordem[i].getNome()).append(": ")
                .append(ordem[i].getVezesUsada()).append("\n");
        }
        return texto.toString();
    }

    /**
     * Clientes ordenados pelo custo total das reparações (volume do §1).
     *
     * @return texto da secção
     */
    public static String textoClientesMaiorVolume() {
        StringBuilder texto = new StringBuilder();
        texto.append("Clientes com maior volume (custo das reparações)\n");
        int capacidade = Main.clientes.size() + Main.reparacoes.size();
        if (capacidade == 0) {
            texto.append("Ainda não há clientes nem reparações.\n");
            return texto.toString();
        }
        String[] nomes = new String[capacidade];
        double[] totais = new double[capacidade];
        int n = Main.clientes.size();
        for (int i = 0; i < Main.clientes.size(); i++) {
            nomes[i] = Main.clientes.get(i).getNome();
            totais[i] = 0;
        }
        for (int i = 0; i < Main.reparacoes.size(); i++) {
            Reparacao r = Main.reparacoes.get(i);
            int idx = indiceNome(nomes, n, r.getNomeCliente());
            if (idx < 0) {
                nomes[n] = r.getNomeCliente();
                totais[n] = r.custo();
                n++;
            } else {
                totais[idx] = totais[idx] + r.custo();
            }
        }
        ordenarPorTotal(nomes, totais, n);
        for (int i = n - 1; i >= 0; i--) {
            texto.append("- ").append(nomes[i]).append(": ")
                .append(String.format(Locale.US, "%.2f eur", totais[i])).append("\n");
        }
        return texto.toString();
    }

    /**
     * Soma dos custos das reparações por dia, semana e mês,
     * usando a data limite como referência (não há data de fatura no tema 8).
     * A semana começa à segunda-feira e vai até hoje.
     *
     * @return texto da secção
     */
    public static String textoFaturacaoPeriodos() {
        StringBuilder texto = new StringBuilder();
        texto.append("Valor faturado (custo das reparações pela data limite)\n");
        LocalDate hoje = LocalDate.now();
        // semana de segunda até hoje, igual em qualquer computador
        LocalDate segunda = hoje.minusDays(hoje.getDayOfWeek().getValue() - 1);
        double dia = 0;
        double semana = 0;
        double mes = 0;
        double total = 0;
        for (int i = 0; i < Main.reparacoes.size(); i++) {
            Reparacao r = Main.reparacoes.get(i);
            double custo = r.custo();
            total = total + custo;
            LocalDate data = parseDataDdMmAaaa(r.getDataLimite());
            if (data == null) {
                continue;
            }
            if (data.equals(hoje)) {
                dia = dia + custo;
            }
            if (!data.isBefore(segunda) && !data.isAfter(hoje)) {
                semana = semana + custo;
            }
            if (data.getYear() == hoje.getYear() && data.getMonth() == hoje.getMonth()) {
                mes = mes + custo;
            }
        }
        texto.append("- Hoje: ").append(String.format(Locale.US, "%.2f eur", dia)).append("\n");
        texto.append("- Esta semana: ").append(String.format(Locale.US, "%.2f eur", semana)).append("\n");
        texto.append("- Este mês: ").append(String.format(Locale.US, "%.2f eur", mes)).append("\n");
        texto.append("- Total (todas as reparações): ")
            .append(String.format(Locale.US, "%.2f eur", total)).append("\n");
        return texto.toString();
    }

    /**
     * Contagem de reparações por estado (útil no tema 8).
     *
     * @return texto da secção
     */
    public static String textoReparacoesPorEstado() {
        StringBuilder texto = new StringBuilder();
        texto.append("Reparações por estado\n");
        if (Main.reparacoes.isEmpty()) {
            texto.append("Ainda não há reparações.\n");
            return texto.toString();
        }
        for (int e = 0; e < Reparacao.ESTADOS.length; e++) {
            int n = 0;
            String estado = Reparacao.ESTADOS[e];
            for (int i = 0; i < Main.reparacoes.size(); i++) {
                if (Main.reparacoes.get(i).getEstado().equals(estado)) {
                    n++;
                }
            }
            texto.append("- ").append(estado).append(": ").append(n).append("\n");
        }
        return texto.toString();
    }

    /**
     * Lê uma data em dd-mm-aaaa sem exigir que seja futura.
     *
     * @param texto data escrita
     * @return a data, ou null se o formato for inválido
     */
    private static LocalDate parseDataDdMmAaaa(String texto) {
        if (texto == null || !texto.matches("\\d{2}-\\d{2}-\\d{4}")) {
            return null;
        }
        try {
            DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd-MM-uuuu")
                .withResolverStyle(ResolverStyle.STRICT);
            return LocalDate.parse(texto, formato);
        } catch (DateTimeParseException e) {
            return null;
        }
    }

    /**
     * Índice do nome nos primeiros n lugares, ou -1.
     *
     * @param nomes nomes já preenchidos
     * @param n quantos nomes estão preenchidos
     * @param nome nome a procurar
     * @return índice, ou -1
     */
    private static int indiceNome(String[] nomes, int n, String nome) {
        for (int i = 0; i < n; i++) {
            if (nomes[i].equals(nome)) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Ordena as peças da menos usada para a mais usada.
     * Não mexe na lista do stock.
     *
     * @param ordem cópia das peças
     */
    private static void ordenarPecas(Peca[] ordem) {
        for (int i = 0; i < ordem.length - 1; i++) {
            for (int j = 0; j < ordem.length - 1 - i; j++) {
                if (ordem[j].getVezesUsada() > ordem[j + 1].getVezesUsada()) {
                    Peca tmp = ordem[j];
                    ordem[j] = ordem[j + 1];
                    ordem[j + 1] = tmp;
                }
            }
        }
    }

    /**
     * Ordena os primeiros n nomes pelo total, do menor para o maior.
     *
     * @param nomes nomes dos clientes
     * @param totais totais em euros
     * @param n quantos clientes há
     */
    private static void ordenarPorTotal(String[] nomes, double[] totais, int n) {
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (totais[j] > totais[j + 1]) {
                    double tmpT = totais[j];
                    totais[j] = totais[j + 1];
                    totais[j + 1] = tmpT;
                    String tmpN = nomes[j];
                    nomes[j] = nomes[j + 1];
                    nomes[j + 1] = tmpN;
                }
            }
        }
    }
}
