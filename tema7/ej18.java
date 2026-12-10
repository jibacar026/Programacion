
import java.util.Scanner;

public class Ejercicio18 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        String cadena;
        int contador = 0;

        System.out.println("Introduce una frase:");
        cadena = teclado.nextLine();

        for (int i = 0; i < cadena.length(); i++) {

            char letra = cadena.charAt(i);

            if (letra >= 'A' && letra <= 'Z') {
                contador++;
            }
        }

        System.out.println("Numero de mayusculas: " + contador);
    }
}
