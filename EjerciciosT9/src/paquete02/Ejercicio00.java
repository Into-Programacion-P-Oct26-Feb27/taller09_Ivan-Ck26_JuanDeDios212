package paquete02;

import java.util.Scanner;

/**
 *
 * @author SALASC
 */
public class Ejercicio00 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("¿Cuantnos elemtos desea ingresar?: ");
        int n = entrada.nextInt();
        entrada.nextLine();

        if (n <= 0) {
            System.out.println("Debe ingresar un tamaño mayor a cero");
            return;
        }
        String[] elementos = new String[n];

        for (int i = 0; i < elementos.length; i++) {
            System.out.println("Ingrese el elemento [" + i + "]: ");
            elementos[i] = entrada.nextLine().trim();
        }

        System.out.print("\nIngrese un texto a buscar en el arreglo: ");
        String buscado = entrada.nextLine().trim();

        int coincidencias = 0;
        System.out.println("\n-- Conenido del arreglo ---");
        for (int i = 0; i < elementos.length; i++) {
            System.out.println("Indice" + i + ": " + elementos[i]);
            if (elementos[i].equalsIgnoreCase(buscado)) {
                coincidencias++;
            }
        }

        System.out.println("\nCoincidencias encontradas para \"" + buscado + "\": " + coincidencias);
        entrada.close();

    }
}
        // TODO code application logic here
