
import java.util.Scanner;

public class Ejercicio22 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        String[] nombres = new String[30];
        int[] horas = new int[30];

        for (int i = 0; i < 30; i++) {

            System.out.println("Introduce el nombre del empleado:");
            nombres[i] = teclado.nextLine();

            System.out.println("Introduce las horas trabajadas:");
            horas[i] = teclado.nextInt();

            teclado.nextLine();
        }

        int mayor = horas[0];
        int menor = horas[0];

        int posicionMayor = 0;
        int posicionMenor = 0;

        for (int i = 1; i < 30; i++) {

            if (horas[i] > mayor) {
                mayor = horas[i];
                posicionMayor = i;
            }

            if (horas[i] < menor) {
                menor = horas[i];
                posicionMenor = i;
            }
        }

        System.out.println("El empleado que mas gana es: " +
                nombres[posicionMayor] + " y cobra " + (mayor * 20) + " euros");

        System.out.println("El empleado que menos gana es: " +
                nombres[posicionMenor] + " y cobra " + (menor * 20) + " euros");
    }
}
