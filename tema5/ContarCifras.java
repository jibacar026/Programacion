import java.util.Scanner;

public class ContarCifras {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.println("Introduce un número entero positivo:");
        int numero = teclado.nextInt();

        int contador = 0;

        while (numero > 0) {
            numero = numero / 10;
            contador++;
        }

        System.out.println("El número tiene " + contador + " cifras.");

    }
}
