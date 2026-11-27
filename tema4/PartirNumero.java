
import java.util.Scanner;

public class PartirNumero {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Introduzca un numero entero positivo: ");
        String numero = input.nextLine();

        System.out.print("Introduzca la posicion a partir de la cual quiere partir el numero: ");
        int posicion = input.nextInt();

        String parte1 = numero.substring(0, posicion - 1);
        String parte2 = numero.substring(posicion - 1);

        System.out.println("Los numeros partidos son el " + parte1 + " y el " + parte2);
    }
}
