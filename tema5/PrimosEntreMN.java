import java.util.Scanner;

public class PrimosEntreMN {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.println("Introduce el primer número:");
        int m = teclado.nextInt();

        System.out.println("Introduce el segundo número:");
        int n = teclado.nextInt();

        for (int i = m; i <= n; i++) {

            boolean primo = true;

            if (i < 2) {
                primo = false;
            }

            for (int j = 2; j < i; j++) {

                if (i % j == 0) {
                    primo = false;
                    break;
                }
            }

            if (primo) {
                System.out.println(i);
            }
        }

    }
}
