import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Exercicio08 {

    private static final int idadeMinima = 18;
    private static final String arquivoCadastro = "cadastro.txt";

    public static String lerNome(Scanner scanner) {
        System.out.print("Nome: ");
        return scanner.nextLine();
    }

    public static int lerIdade(Scanner scanner) {
        System.out.print("Idade: ");
        return Integer.parseInt(scanner.nextLine());
    }

    public static boolean isMaiorDeIdade(int idade) {
        return idade >= idadeMinima;
    }

    public static void salvarCadastro(String nome, int idade, boolean maiorDeIdade) throws IOException {
        try (FileWriter escritor = new FileWriter(arquivoCadastro)) {
            escritor.write("Nome: " + nome + "\n");
            escritor.write("Idade: " + idade + "\n");
            escritor.write("Maior de idade: " + (maiorDeIdade ? "Sim" : "Não") + "\n");
        }
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            String nome = lerNome(scanner);
            int idade = lerIdade(scanner);
            salvarCadastro(nome, idade, isMaiorDeIdade(idade));
            System.out.println("Cadastro salvo em " + arquivoCadastro);
        } catch (NumberFormatException e) {
            System.out.println("Idade inválida: digite apenas números.");
        } catch (IOException e) {
            System.out.println("Erro ao gravar o arquivo: " + e.getMessage());
        }
    }
}
