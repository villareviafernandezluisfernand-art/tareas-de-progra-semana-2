package Evaluador_notas;

import java.util.Scanner;

public class Notas1 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int nota;

        System.out.print("Ingrese una nota entre 0 y 100: ");
        nota = entrada.nextInt();

        if (nota >= 90 && nota <= 100) {
            System.out.println("Excelente");
        } else if (nota >= 80 && nota <= 89) {
            System.out.println("Muy bien");
        } else if (nota >= 60 && nota <= 79) {
            System.out.println("Aprobado");
        } else if (nota >= 0 && nota < 60) {
            System.out.println("Reprobado");
        } else {
            System.out.println("Nota invalida");
        }
        }
}
