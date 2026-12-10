
public class Ejercicio20 {
    public static void main(String[] args) {

        char[] vocales = new char[100];
        int[] contador = new int[5];

        for (int i = 0; i < 100; i++) {

            int aleatorio = (int) (Math.random() * 5);

            vocales[i] = "aeiou".charAt(aleatorio);
        }

        for (int i = 0; i < 100; i++) {

            if (vocales[i] == 'a') {
                contador[0]++;
            } else if (vocales[i] == 'e') {
                contador[1]++;
            } else if (vocales[i] == 'i') {
                contador[2]++;
            } else if (vocales[i] == 'o') {
                contador[3]++;
            } else if (vocales[i] == 'u') {
                contador[4]++;
            }
        }

        System.out.println("La vocal a aparece: " + contador[0]);
        System.out.println("La vocal e aparece: " + contador[1]);
        System.out.println("La vocal i aparece: " + contador[2]);
        System.out.println("La vocal o aparece: " + contador[3]);
        System.out.println("La vocal u aparece: " + contador[4]);
    }
}
