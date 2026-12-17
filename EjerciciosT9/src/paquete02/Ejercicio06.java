/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package paquete02;

import java.util.Locale;
import java.util.Scanner;

/**
 *
 * @author reroes
 */
public class Ejercicio06 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);

        String[] cafe = {"Café tradicional", "Café francés", "Café alemán"};
        double[] precio = {1.5, 2.1, 2.3};
        String cadena = "";

        int tazas = 0;
        double totalPagar = 0;
        double totalFinal = 0;
        int opcion;

        do {
            System.out.println("Ingrese el cafe que desea:\n"
                    +"0. Café tradicional\n" 
                    +"1. Café alemán\n" 
                    +"2. Café francés\n"
                    +"5. Dejar de ordenar\n");
            opcion = entrada.nextInt();
            switch (opcion) {
                case 0:
                    System.out.println("Cuantas tazas desea");
                    tazas = entrada.nextInt();
                    totalPagar = precio[opcion] * tazas;
                    totalFinal = totalFinal + totalPagar;
                    cadena = String.format("%s%s (%d t), valor a pagar $%.2f\n",
                            cadena, cafe[opcion], tazas, totalPagar);
                    break;
                case 1:
                    System.out.println("Cuantas tazas desea");
                    tazas = entrada.nextInt();
                    totalPagar = precio[opcion] * tazas;
                    totalFinal = totalFinal + totalPagar;
                    cadena = String.format("%s%s (%d t), valor a pagar $%.2f\n",
                            cadena, cafe[opcion], tazas, totalPagar);
                    break;
                case 2:
                    System.out.println("Cuantas tazas desea");
                    tazas = entrada.nextInt();
                    totalPagar = precio[opcion] * tazas;
                    totalFinal = totalFinal + totalPagar;
                    cadena = String.format("%s%s (%d t), valor a pagar $%.2f\n",
                            cadena, cafe[opcion], tazas, totalPagar);
                    break;
            }
        } while (opcion != 5);
        cadena = String.format("%sTotal a pagar: %.2f",cadena, totalFinal);
        
        System.out.println(cadena);

    }

}
