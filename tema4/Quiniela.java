
public class Quiniela {
    public static void main(String[] args) {

        int numero = (int)(Math.random() * 10);

        if (numero < 5) {
            System.out.println("1");
        } else if (numero < 8) {
            System.out.println("X");
        } else {
            System.out.println("2");
        }
    }
}
