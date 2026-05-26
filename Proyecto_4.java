/**
 * Nombre del programa: Ejercicio Proyecto 4
 * Autor: Diego De La Cruz 
 */

import java.util.Scanner;

public class Proyecto_4 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int[] numeros = new int[10];
        int divisor;

        for (int i = 0; i < 10; i++) {

            System.out.print("Ingrese numero " + (i + 1) + ": ");
            numeros[i] = teclado.nextInt();
        }

        System.out.print("Ingrese divisor: ");
        divisor = teclado.nextInt();

        System.out.println("Multiplos del divisor:");

        for (int i = 0; i < 10; i++) {

            if (numeros[i] % divisor == 0) {
                System.out.println(numeros[i]);
            }
        }
    }
}