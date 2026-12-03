import java.util.Scanner;

public class RectanguloAsteriscos {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.println("Introduce el número de filas:");
        int filas = teclado.nextInt();

        System.out.println("Introduce el número de columnas:");
        int columnas = teclado.nextInt();

        for (int i = 1; i <= filas; i++) {

            for (int j = 1; j <= columnas; j++) {
                System.out.print("*");
            }

            System.out.println();
        }

    }
}
