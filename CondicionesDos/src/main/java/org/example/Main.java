package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner leerteclado=new Scanner(System.in);
        Integer opcionJugador;
        String nombre;
        String cuidad;
        Integer edad;
        String purpura="\u001B[35m";
        System.out.println(purpura+"Bienvinido al juego de la diversity");

        System.out.println("Cual es tu nombre:");
        nombre=leerteclado.nextLine();

        System.out.println("Donde vives:");
        cuidad=leerteclado.nextLine();
        System.out.println("Que edad tienes:");

        edad=leerteclado.nextInt();

        // Rutina para validar si el jugardor es mayor de 15 años si no no juga

        if (edad>=15){
            System.out.println("Bienvenido vamos a jugar");
            System.out.println("Preparate:");
            System.out.println("Digita tu opción del juego:");
            opcionJugador=leerteclado.nextInt();
            System.out.println("Elegiste"  +opcionJugador);

            if (opcionJugador==1){
                System.out.println("Tu elección es piedra 👊🏾");
            }
            else if (opcionJugador==2){
                System.out.println("Tu elección es papel 🖐🏾");
            }
            else if (opcionJugador==3){
                System.out.println("Tu elección es tijera ✌🏾");
            }
            else {
                System.out.println("Elección INVALIDA ✖");
            }

        }else {
            System.out.println("Lo siento, no puedes jugar");
        }


    }
}