public class Calificacion {
    public static void main(String[] args) {

        double nota = 8.5;

        if (nota >= 9 && nota <= 10) {
            System.out.println("Sobresaliente");

        } else if (nota >= 7) {
            System.out.println("Notable");

        } else if (nota == 6) {
            System.out.println("Bien");

        } else if (nota >= 5) {
            System.out.println("Aprobado");

        } else if (nota >= 0) {
            System.out.println("Suspenso");

        } else {
            System.out.println("Nota inválida");
        }

    }
}
