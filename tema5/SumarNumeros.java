import java.util.Scanner;

public class SumarNumeros {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int numero;
        int suma = 0;

        System.out.println("Introduce un número (0 para terminar):");
        numero = teclado.nextInt();

        while (numero != 0) {

            suma = suma + numero;

            System.out.println("Introduce otro número (0 para terminar):");
            numero = teclado.nextInt();
        }

        System.out.println("La suma total es: " + suma);

    }
}
