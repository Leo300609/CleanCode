public class CalculoDeBonus {

    private static final double TAXA_BONUS = 0.2;

    public static double calcularValor(double SalarioBase) {
        double valorFinal = SalarioBase * TAXA_BONUS;
        return valorFinal;
    }

    public static void main(String[] args) {
        System.out.println(calcularValor(3000.0));
    }
}
