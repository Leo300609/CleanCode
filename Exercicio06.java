public class Exercicio06 {

    public static double somar(double[] valores) {
        double soma = 0;
        for (double valor : valores) {
            soma += valor;
        }
        return soma;
    }

    public static double calcularMedia(double[] valores) {
        return somar(valores) / valores.length;
    }

    public static void exibirMedia(String nomeTurma, double[] notas) {
        System.out.println("Média " + nomeTurma + ": " + calcularMedia(notas));
    }

    public static void main(String[] args) {
        double[] turmaA = {7.5, 8.0, 6.5, 9.0};
        double[] turmaB = {5.0, 6.0, 7.0, 8.0};

        exibirMedia("A", turmaA);
        exibirMedia("B", turmaB);
    }
}
