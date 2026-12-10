
import java.util.Scanner;

public class Ejercicio14 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int[] numeros = new int[10];
        int aux;

        for (int i = 0; i < 10; i++) {
            System.out.println("Introduce un numero:");
            numeros[i] = teclado.nextInt();
        }

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9 - i; j++) {

                if (numeros[j] > numeros[j + 1]) {
                    aux = numeros[j];
                    numeros[j] = numeros[j + 1];
                    numeros[j + 1] = aux;
                }
            }
        }

        System.out.println("Numeros ordenados:");

        for (int i = 0; i < 10; i++) {
            System.out.println(numeros[i]);
        }
    }
}
