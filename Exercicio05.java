public class Exercicio05 {

    public static double somarNotas(double[] notas) {
        double soma = 0;
        for (double nota : notas) {
            soma += nota;
        }
        return soma;
    }

    public static double calcularMedia(double[] notas) {
        return somarNotas(notas) / notas.length;
    }

    public static double encontrarMaiorNota(double[] notas) {
        double maior = notas[0];
        for (double nota : notas) {
            if (nota > maior) {
                maior = nota;
            }
        }
        return maior;
    }

    public static void exibirResultados(double[] notas) {
        System.out.println("Soma: " + somarNotas(notas));
        System.out.println("Média: " + calcularMedia(notas));
        System.out.println("Maior nota: " + encontrarMaiorNota(notas));
    }

    public static void main(String[] args) {
        double[] notas = {7.5, 8.0, 6.5, 9.0, 5.5};
        exibirResultados(notas);
    }
}
