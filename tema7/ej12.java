
import java.util.Scanner;

public class Ejercicio12 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int[] numeros1 = new int[5];
        int[] numeros2 = new int[5];

        for (int i = 0; i < 5; i++) {
            System.out.println("Introduce un numero:");
            numeros1[i] = teclado.nextInt();
        }

        for (int i = 0; i < 5; i++) {
            numeros2[i] = numeros1[i] * 2;
        }

        System.out.println("Segundo array:");

        for (int i = 0; i < 5; i++) {
            System.out.println(numeros2[i]);
        }
    }
}
