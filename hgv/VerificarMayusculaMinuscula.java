package hgv;
import java.util.Scanner;

public class VerificarMayusculaMinuscula {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        // Pedir un carácter al usuario
        System.out.print("Ingrese un carácter: ");
        char letra = entrada.next().charAt(0);

        // Verificar si es mayúscula o minúscula
        if (Character.isUpperCase(letra)) {
            System.out.println("La letra está en MAYÚSCULA.");
        } else if (Character.isLowerCase(letra)) {
            System.out.println("La letra está en minúscula.");
        } else {
            System.out.println("El carácter ingresado no es una letra.");
        }

        entrada.close();
    }
}
