
import java.util.Scanner;

public class SepararNombre {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Introduzca el nombre y los dos apellidos: ");
        String nombreCompleto = input.nextLine();

        int posicion1 = nombreCompleto.indexOf(' ');
        int posicion2 = nombreCompleto.indexOf(' ', posicion1 + 1);

        String nombre = nombreCompleto.substring(0, posicion1);
        String apellido1 = nombreCompleto.substring(posicion1 + 1, posicion2);
        String apellido2 = nombreCompleto.substring(posicion2 + 1);

        System.out.println("Nombre: " + nombre);
        System.out.println("Primer apellido: " + apellido1);
        System.out.println("Segundo apellido: " + apellido2);
    }
}
