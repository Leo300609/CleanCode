public class Exercicio07 {

    private static final int idadeMinima = 18;
    private static final double rendaMinima = 2500.0;

    public static boolean aprovarEmprestimo(double renda, int idade, boolean nomeLimpo) {
        if (idade < idadeMinima) {
            return false;
        }
        if (!nomeLimpo) {
            return false;
        }
        return renda >= rendaMinima;
    }

    public static void main(String[] args) {
        System.out.println(aprovarEmprestimo(3000.0, 25, true));
        System.out.println(aprovarEmprestimo(3000.0, 17, true));
    }
}
