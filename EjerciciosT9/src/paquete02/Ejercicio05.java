/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package paquete02;

import java.util.Scanner;

public class Ejercicio05 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int[] ventas = new int[5];
        String[] dias = {"Lunes", "Martes", "Miercoles", "Jueves", "Viernes"};

        for (int i = 0; i < 5; i++) {
            System.out.print("Ingrese venta del dia " + dias[i] + ": ");
            ventas[i] = entrada.nextInt();
        }

        System.out.println();
        for (int i = 0; i < 5; i++) {
            System.out.println("- " + dias[i] + " $" + ventas[i]);
        }
    }
}