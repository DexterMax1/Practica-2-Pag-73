/**
 * Nombre del programa: Ejercicio Proyecto 3
 * Autor: Diego De La Cruz 
 */

import java.util.Scanner;

public class Proyecto_3 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int[] numeros = new int[10];
        int buscar;
        boolean encontrado = false;

        for (int i = 0; i < 10; i++) {

            System.out.print("Ingrese numero " + (i + 1) + ": ");
            numeros[i] = teclado.nextInt();
        }

        System.out.print("Ingrese numero a buscar: ");
        buscar = teclado.nextInt();

        for (int i = 0; i < 10; i++) {

            if (numeros[i] == buscar) {

                System.out.println("Numero encontrado en la posicion: " + i);
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("Numero no encontrado");
        }
    }
}