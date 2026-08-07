import java.util.Scanner;

public class LeituraDaGertudes {    
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
       int entrada = leitor.nextInt();

        int paginasLidas = 3;
        int saida = entrada / paginasLidas;
        System.out.println(saida + " dias");
        leitor.close();
    }
}
