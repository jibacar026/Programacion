
import java.util.Scanner;

public class Ejercicio24 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        String[] nombres = new String[20];
        double[] notas = new double[20];

        for (int i = 0; i < 20; i++) {

            System.out.println("Introduce el nombre del alumno:");
            nombres[i] = teclado.nextLine();

            System.out.println("Introduce su nota:");
            notas[i] = teclado.nextDouble();
            teclado.nextLine();
        }

        int opcion;
        String buscar;
        boolean encontrado;

        do {
            System.out.println("1. Buscar alumno");
            System.out.println("2. Modificar nota");
            System.out.println("3. Media de todas las notas");
            System.out.println("4. Media de las notas menores de 5");
            System.out.println("5. Alumno con mejor nota");
            System.out.println("6. Alumno con peor nota");
            System.out.println("7. Salir");

            System.out.println("Elige una opcion:");
            opcion = teclado.nextInt();
            teclado.nextLine();

            switch (opcion) {

                case 1:
                    System.out.println("Introduce el nombre:");
                    buscar = teclado.nextLine();

                    encontrado = false;

                    for (int i = 0; i < 20; i++) {
                        if (nombres[i].equalsIgnoreCase(buscar)) {
                            System.out.println("Nombre: " + nombres[i]);
                            System.out.println("Nota: " + notas[i]);
                            encontrado = true;
                        }
                    }

                    if (!encontrado) {
                        System.out.println("Alumno no encontrado");
                    }
                    break;

                case 2:
                    System.out.println("Que alumno quieres modificar?");
                    buscar = teclado.nextLine();

                    encontrado = false;

                    for (int i = 0; i < 20; i++) {
                        if (nombres[i].equalsIgnoreCase(buscar)) {
                            System.out.println("Introduce la nueva nota:");
                            notas[i] = teclado.nextDouble();
                            teclado.nextLine();
                            encontrado = true;
                        }
                    }

                    if (!encontrado) {
                        System.out.println("Alumno no encontrado");
                    }
                    break;

                case 3:
                    double suma = 0;

                    for (int i = 0; i < 20; i++) {
                        suma = suma + notas[i];
                    }

                    System.out.println("La media es: " + suma / 20);
                    break;

                case 4:
                    double sumaSuspensos = 0;
                    int contador = 0;

                    for (int i = 0; i < 20; i++) {
                        if (notas[i] < 5) {
                            sumaSuspensos = sumaSuspensos + notas[i];
                            contador++;
                        }
                    }

                    if (contador > 0) {
                        System.out.println("La media de suspensos es: " +
                                sumaSuspensos / contador);
                    } else {
                        System.out.println("No hay notas menores de 5");
                    }
                    break;

                case 5:
                    int mayor = 0;

                    for (int i = 1; i < 20; i++) {
                        if (notas[i] > notas[mayor]) {
                            mayor = i;
                        }
                    }

                    System.out.println("El alumno con mejor nota es: " +
                            nombres[mayor] + " con un " + notas[mayor]);
                    break;

                case 6:
                    int menor = 0;

                    for (int i = 1; i < 20; i++) {
                        if (notas[i] < notas[menor]) {
                            menor = i;
                        }
                    }

                    System.out.println("El alumno con peor nota es: " +
                            nombres[menor] + " con un " + notas[menor]);
                    break;

                case 7:
                    System.out.println("Saliendo del programa");
                    break;

                default:
                    System.out.println("Opcion incorrecta");
            }

        } while (opcion != 7);
    }
}
