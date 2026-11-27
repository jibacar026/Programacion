
public class CartaAleatoria {
    public static void main(String[] args) {

        int numero = (int)(Math.random() * 13);
        int palo = (int)(Math.random() * 4);

        String carta = "";
        String nombrePalo = "";

        switch (numero) {
            case 0: carta = "2"; break;
            case 1: carta = "3"; break;
            case 2: carta = "4"; break;
            case 3: carta = "5"; break;
            case 4: carta = "6"; break;
            case 5: carta = "7"; break;
            case 6: carta = "8"; break;
            case 7: carta = "9"; break;
            case 8: carta = "10"; break;
            case 9: carta = "J"; break;
            case 10: carta = "Q"; break;
            case 11: carta = "K"; break;
            case 12: carta = "A"; break;
        }

        switch (palo) {
            case 0: nombrePalo = "picas"; break;
            case 1: nombrePalo = "corazones"; break;
            case 2: nombrePalo = "diamantes"; break;
            case 3: nombrePalo = "tréboles"; break;
        }

        System.out.println("La carta elegida es: " + carta + " de " + nombrePalo);
    }
}
