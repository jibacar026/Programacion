package proyectoT1;


//Esta clase agrupa toda la funcionalidad relacionada con la conversión de unidades y monedas
public class Conversor {

	// Constantes
	private static final int VALOR_1000 = 1000;
	private static final int VALOR_100 = 100;
	private static final double VALOR_KM_MILLA = 1.69;
	private static final double VALOR_EURO_DOLAR = 1.09;
	private static final double VALOR_GALON_LITRO = 3.79;

	// Métodos

	//Realiza la conversión de kilometros a metros
	public static int kilometrosMetros(int kms) {
		return kms * VALOR_1000;
	}

	//Realiza la conversión de metros a centímetros
	public static int metrosCentimetros(int m) {
		return m * VALOR_100;
	}
	
	//Realiza la conversión de grados Celsius a Fahrenheit
	public static double celsiusFahrenheit(double gradosCel) {
		return (gradosCel * 9 / 5) + 32;
	}

	//Realiza la conversión de kilogramos a gramos
	public static int kilogramosGramos(int kgs) {
		return kgs * VALOR_1000;
	}
	
	//Realiza la conversión de kilómetros a millas
	public static double kilometroMilla(double km) {
		return km / VALOR_KM_MILLA;
	}
	
	//Realiza la conversión de euros a dólares
	public static double euroDolar(double euro) {
		return euro * VALOR_EURO_DOLAR;
	}
	
	//Realiza la conversión de galones a litros
	public static double galonLitro(double gal) {
		return gal * VALOR_GALON_LITRO;
	}
	
}
