
import java.util.Scanner;

public class ComprobarNumero {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Introduzca un numero: ");
        String numero = input.nextLine();

        boolean correcto = true;

        if (numero.length() < 2 || numero.length() > 7) {
            correcto = false;
        }

        for (int i = 0; i < numero.length(); i++) {

            if (!Character.isDigit(numero.charAt(i))) {
                correcto = false;
            }
        }

        if (correcto) {
            System.out.println("El numero es correcto");
        } else {
            System.out.println("El numero no es correcto");
        }
    }
}
