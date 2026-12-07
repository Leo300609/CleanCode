import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Exercicio09 {

    public static void lerAlunos() {
        try (BufferedReader leitor = new BufferedReader(new FileReader("alunos.txt"))) {
            String linha;
            while ((linha = leitor.readLine()) != null) {
                System.out.println(linha);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Arquivo alunos.txt não encontrado.");
        } catch (IOException e) {
            System.out.println("Erro ao ler o arquivo alunos.txt: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        lerAlunos();
    }
}
