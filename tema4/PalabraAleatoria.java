
public class PalabraAleatoria {
    public static void main(String[] args) {

        String mayusculas = "";
        String minusculas = "";

        for (int i = 0; i < 5; i++) {
            char letra = (char)('A' + (int)(Math.random() * 26));

            mayusculas = mayusculas + letra;
            minusculas = minusculas + Character.toLowerCase(letra);
        }

        System.out.println("Mayusculas: " + mayusculas);
        System.out.println("Minusculas: " + minusculas);
    }
}
