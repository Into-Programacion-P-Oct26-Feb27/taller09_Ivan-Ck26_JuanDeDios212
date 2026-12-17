/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package paquete01;

import java.util.Locale;
import java.util.Scanner;

/**
 *
 * @author reroes
 */
public class Ejercicio {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);

        int elementos;
        

        System.out.println("Ingrese el número de marcas que desea ingresar:");
        elementos = entrada.nextInt();
        entrada.nextLine();
        String[] arregloCadena = new String[elementos];
        int valido = 0;
        for (int i = 0; i <= elementos - 1; i++) {
            while (valido != elementos) {
                System.out.println("Ingrese la marca del auto: ");
                arregloCadena[i] = entrada.nextLine();

                char inicial = arregloCadena[i].charAt(0);
                String inicialDos = String.valueOf(inicial);

                if (inicialDos.toUpperCase().equals("A")
                        || inicialDos.toUpperCase().equals("C")
                        || inicialDos.toUpperCase().equals("T")) {
                    System.out.println("Marca no válida");
                
                
                }else{
                    valido = valido+1;
                }
            }
            
        }
    }
}
