import java.util.Scanner;

public class NumerosFactoriales {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.println("Introduce un número:");
        int numero = teclado.nextInt();

        for (int i = 1; i <= numero; i++) {

            int factorial = 1;

            for (int j = 1; j <= i; j++) {
                factorial = factorial * j;
            }

            System.out.println(i + "! = " + factorial);
        }

    }
}
