import java.util.Scanner;

public class IndustriaDaMulta {
 public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int velocidadeAtual = leitor.nextInt();

        int velocidadeMaxima = 60;

        System.out.println(velocidadeAtual > velocidadeMaxima ? "Foi multado" : "Nao foi multado");

        leitor.close();
    }
}
