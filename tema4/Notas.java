
import java.util.Scanner;

public class Notas {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double nota;
        double suma = 0;
        double max = 0;
        double min = 10;

        for (int i = 1; i <= 5; i++) {

            System.out.print("Introduzca la nota " + i + ": ");
            nota = input.nextDouble();

            double alza = Math.ceil(nota * 10) / 10;
            double baja = Math.floor(nota * 10) / 10;
            int truncada = (int) nota;

            System.out.println("Al alza: " + alza);
            System.out.println("A la baja: " + baja);
            System.out.println("Truncada en unidades: " + truncada);

            suma = suma + nota;

            if (nota > max) {
                max = nota;
            }

            if (nota < min) {
                min = nota;
            }
        }

        double media = suma / 5;

        System.out.println("Media: " + media);
        System.out.println("Nota maxima: " + max);
        System.out.println("Nota minima: " + min);
    }
}
