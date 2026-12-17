/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package paquete02;

import java.util.Scanner;

public class Ejercicio01 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int cantidad;
        int rango1 = 0;       // 1 a 5
        int rango2 = 0;       // 6 a 10
        int fueraDeRango = 0; // cualquier otro valor

        System.out.print("¿Cuantas respuestas va a ingresar?: ");
        cantidad = entrada.nextInt();

        int[] respuestas = new int[cantidad];

        for (int i = 0; i < cantidad; i++) {
            System.out.print("Ingrese respuesta " + (i + 1) + " (1 a 10): ");
            respuestas[i] = entrada.nextInt();

            if (respuestas[i] >= 1 && respuestas[i] <= 5) {
                rango1 = rango1 + 1;
            } else {
                if (respuestas[i] >= 6 && respuestas[i] <= 10) {
                    rango2 = rango2 + 1;
                } else {
                    fueraDeRango = fueraDeRango + 1;
                }
            }
        }

        System.out.println("\nRango 1 - 5: " + rango1);
        System.out.println("Rango 6 - 10: " + rango2);
        System.out.println("fuera-de-rango: " + fueraDeRango);
    }
}