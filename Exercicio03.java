public class Exercicio03 {

    public static final double valorMinimoParaDesconto = 200.0;
    public static final double percentualDesconto = 0.10;
    public static final double taxaFrete = 15.0;

    public static double calcularTotal(double valor) {
        if (valor > valorMinimoParaDesconto) {
            return valor - (valor * percentualDesconto);
        }
        return valor + taxaFrete;
    }

    public static void main(String[] args) {
        System.out.println(calcularTotal(250.0));
        System.out.println(calcularTotal(100.0));
    }
}
