import java.util.Scanner;

public class DiasDelMes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el número de mes (1-12): ");
        int mes = sc.nextInt();

        String nombreMes;
        int dias;

        switch (mes) {
            case 1:
                nombreMes = "Enero";
                dias = 31;
                break;
            case 2:
                nombreMes = "Febrero";
                dias = 28; // Puedes usar 29 si quieres contemplar años bisiestos
                break;
            case 3:
                nombreMes = "Marzo";
                dias = 31;
                break;
            case 4:
                nombreMes = "Abril";
                dias = 30;
                break;
            case 5:
                nombreMes = "Mayo";
                dias = 31;
                break;
            case 6:
                nombreMes = "Junio";
                dias = 30;
                break;
            case 7:
                nombreMes = "Julio";
                dias = 31;
                break;
            case 8:
                nombreMes = "Agosto";
                dias = 31;
                break;
            case 9:
                nombreMes = "Septiembre";
                dias = 30;
                break;
            case 10:
                nombreMes = "Octubre";
                dias = 31;
                break;
            case 11:
                nombreMes = "Noviembre";
                dias = 30;
                break;
            case 12:
                nombreMes = "Diciembre";
                dias = 31;
                break;
            default:
                nombreMes = "Mes inválido";
                dias = 0;
        }

        if (dias > 0) {
            System.out.println("Mes: " + nombreMes);
            System.out.println("Cantidad de días: " + dias);
        } else {
            System.out.println("Número de mes no válido. Debe estar entre 1 y 12.");
        }

        sc.close();
    }
}
