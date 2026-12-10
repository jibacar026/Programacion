
import java.util.Scanner;

public class Ejercicio9 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int[] numeros = new int[10];
        int suma = 0;
        double media;

        for (int i = 0; i < 10; i++) {
            System.out.println("Introduce un numero:");
            numeros[i] = teclado.nextInt();

            suma = suma + numeros[i];
        }

        media = (double) suma / 10;

        System.out.println("La media es: " + media);
    }
}
