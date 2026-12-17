/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package paquete02;

public class Ejercicio03 {

    public static void main(String[] args) {
        int[] arreglo = {1, 10, 11, 12, 12, 13, 16, 2, 3, 4, 9, 10, 21};
        int suma = 0;
        double media;
        int arriba = 0;
        int debajo = 0;

        for (int i = 0; i < arreglo.length; i++) {
            suma = suma + arreglo[i];
        }

        media = (double) suma / arreglo.length;

        for (int i = 0; i < arreglo.length; i++) {
            if (arreglo[i] > media) {
                arriba = arriba + 1;
            } else {
                if (arreglo[i] < media) {
                    debajo = debajo + 1;
                }
            }
        }

        System.out.println("Media aritmética: " + media);
        System.out.println("Arriba de la media: " + arriba);
        System.out.println("Por debajo de la media: " + debajo);
    }
}