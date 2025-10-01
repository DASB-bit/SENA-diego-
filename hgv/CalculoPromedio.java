package hgv;
import java.util.Scanner;
public class CalculoPromedio {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("ingresa la cantidad de amprendices:");
        int cantidad = entrada.nextInt();
        
        double sumaNotas = 0;


        for (int i = 1; i <= cantidad; i++){
            System.out.print("ingresa las notas de los aprendieces" + i + ":");
            double nota = entrada.nextDouble();
            sumaNotas += nota; 
        }
    double promedio = sumaNotas / cantidad;
    System.out.println("\nEl promedio general del grupo es:" + promedio);; 
       entrada.close(); 
    }
}
