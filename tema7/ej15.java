
import java.util.Scanner;

public class Ejercicio15 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int[] numeros = new int[20];
        int buscar;
        boolean encontrado = false;

        for (int i = 0; i < 20; i++) {
            System.out.println("Introduce un numero:");
            numeros[i] = teclado.nextInt();
        }

        System.out.println("Que numero quieres buscar?");
        buscar = teclado.nextInt();

        for (int i = 0; i < 20; i++) {

            if (numeros[i] == buscar) {
                encontrado = true;
            }
        }

        if (encontrado == true) {
            System.out.println("El numero esta en el array");
        } else {
            System.out.println("El numero no esta en el array");
        }
    }
}
