package proyectoT1;

import java.util.Scanner;

//Esta clase agrupa toda la funcionalidad relacionada con la impresión y recuperación de datos en consola
public class Consola {

	// Constantes
	public final static int OPCION_CELSIUS_FAHRENHEIT = 1;
	public final static int OPCION_EURO_DOLAR = 2;
	public final static int OPCION_GALON_LITRO = 3;
	public final static int OPCION_KILOGRAMOS_GRAMOS = 4;
	public final static int OPCION_KILOMETROS_MILLA = 5;
	public final static int OPCION_KILOMETROS_METROS = 6;
	public final static int OPCION_METROS_CENTIMETROS = 7;
	public final static int OPCION_SALIR = 0;

	//Variables
	private static Scanner sc = new Scanner(System.in);

	// Métodos

	// Muestra el menú en consola
	public static void mostrarMenu() {
		System.out.println("\nMENU CONVERSIONES");
		System.out.println("1- De celsius a fahrenheit");
		System.out.println("2- De euro a dolar");
		System.out.println("3- De galón a litro");
		System.out.println("4- De kilogramos a gramos");
		System.out.println("5- De kilometro a milla");
		System.out.println("6- De kilómetros a metros");
		System.out.println("7- De metros a centímetros");
		System.out.println("0- Salir");
	}

	// Obtiene la opción del menú seleccionada por el usuario
	public static int obtenerOpcionMenu() {
		int opcion;
		do {
			System.out.print("Introduzca la opción deseada: ");
			opcion = sc.nextInt();
			if (!esOpcionValida(opcion))
				System.err.println("Opción no válida");

		} while (!esOpcionValida(opcion));

		return opcion;
	}

	// Obtiene el número en formato decimal escrito por el usuario
	public static double obtenerDouble() {
		System.out.print("Introduzca el valor en formato decimal: ");
		return sc.nextDouble();
	}

	// Obtiene el número en formato entero escrito por el usuario
	public static int obtenerInt() {
		System.out.print("Introduzca el valor sin decimalesl: ");
		return sc.nextInt();
	}

	// Cierra el Scanner
	public static void Cerrar() {
		sc.close();
	}

	// Comprueba si la opción seleccionada por el usuario es válida
	private static boolean esOpcionValida(int opcion) {
		return opcion >= 0 && opcion <= 7;
	}

}
