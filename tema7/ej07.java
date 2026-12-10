
import java.util.Scanner;

public class Ejercicio7 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int[] numeros = new int[10];

        int suma = 0;
        int resta = 0;
        int multiplicacion = 1;
        double division = 0;

        for (int i = 0; i < 10; i++) {
            System.out.println("Introduce un numero:");
            numeros[i] = teclado.nextInt();
        }

        suma = numeros[0];
        resta = numeros[0];
        division = numeros[0];

        for (int i = 1; i < 10; i++) {

            suma = suma + numeros[i];
            resta = resta - numeros[i];
            multiplicacion = multiplicacion * numeros[i];

            if (numeros[i] != 0) {
                division = division / numeros[i];
            } else {
                System.out.println("No se puede dividir entre cero");
            }
        }

        System.out.println("Suma: " + suma);
        System.out.println("Resta: " + resta);
        System.out.println("Multiplicacion: " + multiplicacion);
        System.out.println("Division: " + division);
    }
}
