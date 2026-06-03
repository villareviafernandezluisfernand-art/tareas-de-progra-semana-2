package tarifas;
import java.util.Scanner;

public class Tarifas {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        String dia;
        int minutos;
        int tarifa = 0;

        System.out.print("Ingrese el dia de la semana: ");
        dia = entrada.nextLine().toLowerCase();

        System.out.print("Ingrese la cantidad de minutos: ");
        minutos = entrada.nextInt();

        switch (dia) {
            case "lunes":
            case "martes":
            case "miercoles":
            case "jueves":
            case "viernes":
                tarifa = 50;
                break;

            case "sabado":
                tarifa = 30;
                break;

            case "domingo":
                tarifa = 20;
                break;

            default:
                System.out.println("Error: dia no valido");
                return;
        }

        int total = minutos * tarifa;

       System.out.println("Monto a pagar: " + total + " colones");
    }
}
