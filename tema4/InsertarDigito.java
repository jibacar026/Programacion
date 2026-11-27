
import java.util.Scanner;

public class InsertarDigito {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Introduzca un numero entero positivo: ");
        String numero = input.nextLine();

        System.out.print("Introduzca la posicion donde quiere insertar: ");
        int posicion = input.nextInt();

        System.out.print("Introduzca el digito que quiere insertar: ");
        int digito = input.nextInt();

        String parte1 = numero.substring(0, posicion - 1);
        String parte2 = numero.substring(posicion - 1);

        String resultado = parte1 + digito + parte2;

        System.out.println("El numero resultante es " + resultado);
    }
}
