import java.util.Scanner;

public class NumerosPares {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.println("Introduce un número:");
        int numero = teclado.nextInt();

        for (int i = 2; i <= numero; i += 2) {
            System.out.println(i);
        }

    }
}
