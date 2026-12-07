public class SistemaDeComissao {

    private static final double limite_faixa_baixa = 1000.0;
    private static final double limite_faixa_media = 5000.0;
    private static final double percentual_faixa_baixa = 0.05;
    private static final double percentual_faixa_media = 0.10;
    private static final double percentual_faixa_alta = 0.15;

    public static double calcularComissao(double valorVenda) {
        if (valorVenda <= 0) {
            return 0;
        }
        return valorVenda * obterPercentual(valorVenda);
    }

    private static double obterPercentual(double valorVenda) {
        if (valorVenda < limite_faixa_baixa) {
            return percentual_faixa_baixa;
        }
        if (valorVenda <= limite_faixa_media) {
            return percentual_faixa_media;
        }
        return percentual_faixa_alta;
    }

    public static void main(String[] args) {
        double valorVenda = 6000.0;
        System.out.println("Comissão: " + calcularComissao(valorVenda));
    }
}
