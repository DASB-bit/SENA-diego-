package hgv;
import java.util.Scanner;

public class EncuestaEdades {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int[] edades = new int[10]; 
        int suma = 0;
        int mayor, menor;

        for (int i = 0; i < edades.length; i++) {
            System.out.print("Ingrese la edad del participante " + (i + 1) + ": ");
            edades[i] = entrada.nextInt();
            suma += edades[i];
        }

        mayor = edades[0];
        menor = edades[0];

        for (int i = 1; i < edades.length; i++) {
            if (edades[i] > mayor) {
                mayor = edades[i];
            }
            if (edades[i] < menor) {
                menor = edades[i];
            }
        }

        double promedio = (double) suma / edades.length;

        System.out.println("\nResultados de la encuesta:");
        System.out.println("Edad mayor: " + mayor);
        System.out.println("Edad menor: " + menor);
        System.out.println("Promedio de edades: " + promedio);

        entrada.close();
    }
}
