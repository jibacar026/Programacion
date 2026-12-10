
import java.util.Scanner;

public class Ejercicio16 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        String cadena;

        System.out.println("Introduce una frase:");
        cadena = teclado.nextLine();

        for (int i = cadena.length() - 1; i >= 0; i--) {
            System.out.print(cadena.charAt(i));
        }
    }
}
