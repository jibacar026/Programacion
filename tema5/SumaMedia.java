import java.util.Scanner;

public class SumaMedia {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double numero;
        double suma = 0;
        int contador = 0;

        System.out.println("Introduce un número (0 para terminar):");
        numero = teclado.nextDouble();

        while (numero != 0) {

            suma = suma + numero;
            contador++;

            System.out.println("Introduce otro número (0 para terminar):");
            numero = teclado.nextDouble();
        }

        if (contador > 0) {
            double media = suma / contador;

            System.out.println("La suma es: " + suma);
            System.out.println("La media es: " + media);
        } else {
            System.out.println("No se han introducido números.");
        }

    }
}
