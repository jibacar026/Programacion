package proyectoT1;

public class Main {

	public static void main(String[] args) {

		int opcion = Consola.OPCION_SALIR;
		do {
			//Muestra el menú de la aplicación
			Consola.mostrarMenu();
			//Obtiene la opción seleccionada por el usuario
			opcion = Consola.obtenerOpcionMenu();
			
			//Evalua las distintas opciones disponibles en el menú y realiza la conversión
			switch (opcion) {

			case Consola.OPCION_CELSIUS_FAHRENHEIT:
				System.out.println("**Conversor de celcius a fahrenheit**");
				System.out.print(
						"El valor en Fahrenheit es: " + Conversor.celsiusFahrenheit(Consola.obtenerDouble()) + "F");
				break;

			case Consola.OPCION_EURO_DOLAR:
				System.out.println("**Conversor de euros a dólares**");
				System.out.print("El valor en dólares es: " + Conversor.euroDolar(Consola.obtenerDouble()) + "$");
				break;

			case Consola.OPCION_GALON_LITRO:
				System.out.println("**Conversor de galones a litros**");
				System.out.print("El valor en litros es: " + Conversor.galonLitro(Consola.obtenerDouble()) + "L");
				break;

			case Consola.OPCION_KILOGRAMOS_GRAMOS:
				System.out.println("**Conversor de kilogramos a gramos**");
				System.out.print("El valor en gramos es: " + Conversor.kilogramosGramos(Consola.obtenerInt()) + "g");
				break;

			case Consola.OPCION_KILOMETROS_METROS:
				System.out.println("**Conversor de kilómetros a metros**");
				System.out.print("El valor en metros es: " + Conversor.kilometrosMetros(Consola.obtenerInt()) + "m");
				break;

			case Consola.OPCION_KILOMETROS_MILLA:
				System.out.println("**Conversor de kilómetros a millas**");
				System.out.print("El valor en millas es: " + Conversor.kilometroMilla(Consola.obtenerDouble()) + "M");
				break;

			case Consola.OPCION_METROS_CENTIMETROS:
				System.out.println("**Conversor de metros a centímetros**");
				System.out.print(
						"El valor en centímetros es: " + Conversor.metrosCentimetros(Consola.obtenerInt()) + "cm");
				break;
			}
			//Mientras la opción sea diferente de salir el programa sigue en ejecución
		} while (opcion != Consola.OPCION_SALIR);
		System.out.println("Saliendo...");

		Consola.Cerrar();
	}

}
