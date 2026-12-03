import java.util.Scanner;

public class CuadradoNumerico {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.println("Introduce un número:");
        int n = teclado.nextInt();

        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= n; j++) {
                System.out.print(j);
            }

            System.out.println();
        }

    }
}
