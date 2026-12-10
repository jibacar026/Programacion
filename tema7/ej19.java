
import java.util.Scanner;

public class Ejercicio19 {

    public static String encriptar(String cadena) {

        String resultado = "";

        for (int i = 0; i < cadena.length(); i++) {
            char letra = cadena.charAt(i);
            letra = (char) (letra + 3);
            resultado = resultado + letra;
        }

        return resultado;
    }

    public static String desencriptar(String cadena) {

        String resultado = "";

        for (int i = 0; i < cadena.length(); i++) {
            char letra = cadena.charAt(i);
            letra = (char) (letra - 3);
            resultado = resultado + letra;
        }

        return resultado;
    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        String frase;
        String cifrada;

        System.out.println("Introduce una frase:");
        frase = teclado.nextLine();

        cifrada = encriptar(frase);

        System.out.println("Frase encriptada: " + cifrada);
        System.out.println("Frase desencriptada: " + desencriptar(cifrada));
    }
}
