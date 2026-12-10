
import java.util.Scanner;

public class Ejercicio23 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        String[] nombres = new String[10];
        double[] precios = new double[10];
        int[] stock = new int[10];

        int opcion;
        String buscar;
        boolean encontrado;

        do {
            System.out.println("1. Dar de alta un producto");
            System.out.println("2. Buscar un producto");
            System.out.println("3. Modificar stock y precio");
            System.out.println("4. Salir");
            System.out.println("Elige una opcion:");

            opcion = teclado.nextInt();
            teclado.nextLine();

            switch (opcion) {

                case 1:
                    for (int i = 0; i < 10; i++) {
                        if (nombres[i] == null) {

                            System.out.println("Introduce el nombre:");
                            nombres[i] = teclado.nextLine();

                            System.out.println("Introduce el precio:");
                            precios[i] = teclado.nextDouble();

                            System.out.println("Introduce el stock:");
                            stock[i] = teclado.nextInt();
                            teclado.nextLine();

                            break;
                        }
                    }
                    break;

                case 2:
                    System.out.println("Que producto quieres buscar?");
                    buscar = teclado.nextLine();

                    encontrado = false;

                    for (int i = 0; i < 10; i++) {
                        if (nombres[i] != null &&
                            nombres[i].equalsIgnoreCase(buscar)) {

                            System.out.println("Nombre: " + nombres[i]);
                            System.out.println("Precio: " + precios[i]);
                            System.out.println("Stock: " + stock[i]);

                            encontrado = true;
                        }
                    }

                    if (encontrado == false) {
                        System.out.println("Producto no encontrado");
                    }
                    break;

                case 3:
                    System.out.println("Que producto quieres modificar?");
                    buscar = teclado.nextLine();

                    encontrado = false;

                    for (int i = 0; i < 10; i++) {
                        if (nombres[i] != null &&
                            nombres[i].equalsIgnoreCase(buscar)) {

                            System.out.println("Introduce el nuevo precio:");
                            precios[i] = teclado.nextDouble();

                            System.out.println("Introduce el nuevo stock:");
                            stock[i] = teclado.nextInt();
                            teclado.nextLine();

                            encontrado = true;
                        }
                    }

                    if (encontrado == false) {
                        System.out.println("Producto no encontrado");
                    }
                    break;

                case 4:
                    System.out.println("Saliendo del programa");
                    break;

                default:
                    System.out.println("Opcion incorrecta");
            }

        } while (opcion != 4);
    }
}
