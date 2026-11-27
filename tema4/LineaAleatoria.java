
public class LineaAleatoria {
    public static void main(String[] args) {

        String caracteres = "#$€&";

        for (int i = 0; i < 5; i++) {
            int numero = (int)(Math.random() * 4);

            System.out.print(caracteres.charAt(numero));
        }
    }
}
