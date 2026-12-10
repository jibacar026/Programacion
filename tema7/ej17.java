
import java.util.Scanner;

public class Ejercicio17 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        String cadena;
        int contador = 0;

        System.out.println("Introduce una frase:");
        cadena = teclado.nextLine();

        for (int i = 0; i < cadena.length(); i++) {

            char letra = cadena.charAt(i);

            if (letra == 'a' || letra == 'e' || letra == 'i' ||
                letra == 'o' || letra == 'u' ||
                letra == 'A' || letra == 'E' || letra == 'I' ||
                letra == 'O' || letra == 'U') {

                contador++;
            }
        }

        System.out.println("Numero de vocales: " + contador);
    }
}
