
import java.util.Scanner;

public class Ejercicio21 {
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

        for (int i = 0; i < 30; i++) {

            int sueldo = horas[i] * 20;

            System.out.println("El empleado " + nombres[i] +
                    " cobrara " + sueldo + " euros");
        }
    }
}
