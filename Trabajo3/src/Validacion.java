package Validacion;

import java.util.Scanner;

public class Validacion {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        String usuario;
        String contrasena;

        System.out.print("Ingrese el usuario: ");
        usuario = entrada.nextLine();

        System.out.print("Ingrese la contraseña: ");
        contrasena = entrada.nextLine();

        if (usuario.equals("admin") && contrasena.equals("1234")) {
            System.out.println("Acceso concedido");
        } else {
            System.out.println("Acceso denegado");
        }
    }
}