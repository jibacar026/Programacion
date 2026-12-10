
import java.util.Scanner;

public class Ejercicio13 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int[] numeros1 = new int[5];
        int[] numeros2 = new int[5];
        int[] numeros3 = new int[10];

        int aux;

        for (int i = 0; i < 5; i++) {
            System.out.println("Introduce un numero:");
            numeros1[i] = teclado.nextInt();
        }

        for (int i = 0; i < 5; i++) {
            numeros2[i] = numeros1[i] * 2;
        }

        for (int i = 0; i < 5; i++) {
            numeros3[i] = numeros1[i];
            numeros3[i + 5] = numeros2[i];
        }

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9 - i; j++) {

                if (numeros3[j] > numeros3[j + 1]) {
                    aux = numeros3[j];
                    numeros3[j] = numeros3[j + 1];
                    numeros3[j + 1] = aux;
                }
            }
        }

        System.out.println("Numeros ordenados:");

        for (int i = 0; i < 10; i++) {
            System.out.println(numeros3[i]);
        }
    }
}
