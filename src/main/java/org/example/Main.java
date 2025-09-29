package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Membresia SMARFIT 🏋️");
        System.out.println("++++++++++++++++++++");
        //Objetivo: crear un software que permita
        //el ingreso de un usuario con nombre y contraseña
        //que solo permita hasta 3 intentos
        // y si no logra ingresar correctamente, lo bloquee

        //1. Simulando los datos de BD
        String nombreGuardadoBD="andrea27";
        String contraseñaGuardadaBD="tami10";

        //2. Capturando los datos del usuario:


        //3. Comparar si los datos coinciden o no

        //4.Contador de opciones(Intentos)
        Integer contador=0;
        while (contador<3){Scanner leerTeclado= new Scanner(System.in);
            System.out.println("1. Digita tu usuario: 👨🏻‍🦲");
            String nombreDigitado= leerTeclado.nextLine();
            System.out.println("2. Digita tu contraseña 🔏");
            String contraseñaDigitada= leerTeclado.nextLine();

            if (nombreGuardadoBD.equals(nombreDigitado) && contraseñaGuardadaBD.equals(contraseñaDigitada)){
                System.out.println("Bienvenido");
                break;
            }else{
                System.out.println("Lo siento, no puedes entrar");
                contador++;
            }
        }

    }
}