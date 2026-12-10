
import java.util.Scanner;

public class Ejercicio11 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int[] numeros1 = new int[5];
        int[] numeros2 = new int[5];
        int[] numeros3 = new int[10];

        for (int i = 0; i < 5; i++) {
            System.out.println("Introduce un numero para el primer array:");
            numeros1[i] = teclado.nextInt();
        }

        for (int i = 0; i < 5; i++) {
            System.out.println("Introduce un numero para el segundo array:");
            numeros2[i] = teclado.nextInt();
        }

        for (int i = 0; i < 5; i++) {
            numeros3[i] = numeros1[i];
        }

        for (int i = 0; i < 5; i++) {
            numeros3[i + 5] = numeros2[i];
        }

        System.out.println("Los numeros del tercer array son:");

        for (int i = 0; i < 10; i++) {
            System.out.println(numeros3[i]);
        }
    }
}
