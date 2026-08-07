import java.util.Scanner;

public class MesadaDoSobrinho {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int entrada = scanner.nextInt();

        int mesada = 50;
        int saida = entrada * mesada;

        System.out.println(saida);

        scanner.close();
    }
}