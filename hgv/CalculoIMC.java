package hgv;
import java.util.Scanner;
public class CalculoIMC {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        System.out.print("Ingrese la estatura en metros: ");
        float estatura = sc.nextFloat();
        
        // Entradas
        System.out.print("Ingrese el peso en kilogramos: ");
        float peso = sc.nextFloat();

        // Cálculo del IMC
        float imc = peso / (estatura * estatura);

        // Mostrar el IMC
        System.out.printf("Su IMC es: %.2f%n", imc);

        // Clasificación según el IMC
        if (imc < 16) {
            System.out.println("Resultado: Delgadez severa");
        } else if (imc >= 16 && imc < 17) {
            System.out.println("Resultado: Delgadez moderada");
        } else if (imc >= 17 && imc < 18.5) {
            System.out.println("Resultado: Delgadez leve");
        } else if (imc >= 18.5 && imc < 25) {
            System.out.println("Resultado: Peso normal");
        } else if (imc >= 25 && imc < 30) {
            System.out.println("Resultado: Sobrepeso");
        } else if (imc >= 30 && imc < 35) {
            System.out.println("Resultado: Obesidad leve");
        } else if (imc >= 35 && imc < 40) {
            System.out.println("Resultado: Obesidad moderada");
        } else {
            System.out.println("Resultado: Obesidad mórbida");
        }

        sc.close();
    }
}

