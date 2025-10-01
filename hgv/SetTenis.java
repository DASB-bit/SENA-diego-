package hgv;
import java.util.Scanner;

public class SetTenis {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Entradas
        System.out.print("Ingrese juegos ganados por A: ");
        int a = sc.nextInt();

        System.out.print("Ingrese juegos ganados por B: ");
        int b = sc.nextInt();

        // Validación
        if (esValido(a, b)) {
            if (a > b) {
                System.out.println("El ganador es el Jugador A con marcador " + a + "-" + b);
            } else {
                System.out.println("El ganador es el Jugador B con marcador " + b + "-" + a);
            }
        } else {
            System.out.println("Marcador incorrecto o el set aún no ha terminado.");
        }

        sc.close();
    }

    // Método para validar el marcador
    public static boolean esValido(int a, int b) {
        // Nadie puede superar 7 juegos
        if (a > 7 || b > 7) return false;

        // Gana un jugador con 6 si el otro tiene 0-4
        if (a == 6 && b <= 4) return true;
        if (b == 6 && a <= 4) return true;

        // Caso 7-5 o 7-6
        if (a == 7 && (b == 5 || b == 6)) return true;
        if (b == 7 && (a == 5 || a == 6)) return true;

        return false; // Otros resultados no válidos
    }
}
