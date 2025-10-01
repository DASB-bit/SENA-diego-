package hgv;

import java.util.Scanner;

public class ConversionCmMetros {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        // Mensaje inicial
        System.out.print("Introduzca el número en cm: ");
        double centimetros = entrada.nextDouble(); // puede ser entero o decimal

        // Conversión
        double metros = centimetros / 100;

        // Mostrar resultado
        System.out.println("El número convertido a metros es: " + metros);

        entrada.close();
    }
}
