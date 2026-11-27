
public class LineaAleatoria2 {
    public static void main(String[] args) {

        String caracteres = "*-=.|@";

        for (int i = 0; i < 5; i++) {
            int numero = (int)(Math.random() * 6);

            System.out.print(caracteres.charAt(numero));
        }
    }
}
