/**
 * Nombre del programa: Ejercicio Proyecto 2
 * Autor: Diego De La Cruz 
 */


import java.util.Scanner;

public class Proyecto_2 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int numero;
        int mayor = 0;
        int menor = 0;

        for (int i = 1; i <= 10; i++) {

            System.out.print("Ingrese numero " + i + ": ");
            numero = teclado.nextInt();

            if (i == 1) {
                mayor = numero;
                menor = numero;
            }

            if (numero > mayor) {
                mayor = numero;
            }

            if (numero < menor) {
                menor = numero;
            }
        }

        System.out.println("Numero mayor: " + mayor);
        System.out.println("Numero menor: " + menor);
    }
}