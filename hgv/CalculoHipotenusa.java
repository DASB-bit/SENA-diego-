package hgv;
import java.util.Scanner;

public class CalculoHipotenusa {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        // Pedir los catetos
        System.out.print("Ingrese el valor del cateto 1: ");
        double cateto1 = entrada.nextDouble();

        System.out.print("Ingrese el valor del cateto 2: ");
        double cateto2 = entrada.nextDouble();

        // Calcular la hipotenusa
        double hipotenusa = Math.sqrt((cateto1 * cateto1) + (cateto2 * cateto2));

        // Mostrar resultado
        System.out.println("La hipotenusa es: " + hipotenusa);

        entrada.close();
    }
}
