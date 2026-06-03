
package Carreras;
import java.util.Scanner;

public class Carreras {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int opcion;
        double promedio;

        System.out.println("Carreras disponibles:");
        System.out.println("1. Ingenieria");
        System.out.println("2. Psicologia");
        System.out.println("3. Administracion");

        System.out.print("Seleccione una carrera: ");
        opcion = entrada.nextInt();

        System.out.print("Ingrese su promedio de secundaria: ");
        promedio = entrada.nextDouble();

        switch (opcion) {

            case 1:
                if (promedio >= 85) {
                    System.out.println("Puede ingresar a Ingenieria");
                } else {
                    System.out.println("No cumple con el requisito para esta carrera");
                }
                break;

            case 2:
                if (promedio >= 80) {
                    System.out.println("Puede ingresar a Psicologia");
                } else {
                    System.out.println("No cumple con el requisito para esta carrera");
                }
                break;

            case 3:
                if (promedio >= 75) {
                    System.out.println("Puede ingresar a Administracion");
                } else {
                    System.out.println("No cumple con el requisito para esta carrera");
                }
                break;

            default:
                System.out.println("Opcion invalida");
        }
    }
}
