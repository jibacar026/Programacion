
import java.util.Scanner;

public class DividirPalabra {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Introduzca una palabra: ");
        String palabra = input.nextLine();

        int posicion = palabra.indexOf('A');

        String parte1 = palabra.substring(0, posicion);
        String parte2 = palabra.substring(posicion);

        System.out.println("Primera parte: " + parte1);
        System.out.println("Segunda parte: " + parte2);
    }
}
