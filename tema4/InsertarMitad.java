
import java.util.Scanner;

public class InsertarMitad {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Introduzca una cadena: ");
        String cadena = input.nextLine();

        int mitad = cadena.length() / 2;

        String parte1 = cadena.substring(0, mitad);
        String parte2 = cadena.substring(mitad);

        String resultado = parte1 + "<>" + parte2;

        System.out.println("Resultado: " + resultado);
    }
}
