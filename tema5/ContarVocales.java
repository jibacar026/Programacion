import java.util.Scanner;

public class ContarVocales {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.println("Introduce una frase:");
        String frase = teclado.nextLine();

        int contador = 0;

        for (int i = 0; i < frase.length(); i++) {

            char letra = frase.charAt(i);

            if (letra == 'a' || letra == 'e' || letra == 'i' ||
                letra == 'o' || letra == 'u' ||
                letra == 'A' || letra == 'E' || letra == 'I' ||
                letra == 'O' || letra == 'U') {

                contador++;
            }
        }

        System.out.println("El número de vocales es: " + contador);

    }
}
