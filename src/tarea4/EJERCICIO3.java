
package tarea4;

import java.util.Scanner;

public class EJERCICIO3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int [] numero = new int [6];
        System.out.println("INGRESE 5 NUMEROS POSITIVOS");
        for (int i = 0;i<6;i++)
        {
            System.out.print("Ingrese el número " + (i + 1) + ": ");
            numero[i] = sc.nextInt();
        }
        System.out.println("");
        System.out.println("LOS NUMEROS EN ORDEN INVERSO ");
        for (int i = 5;i>=0;i--)
        {
            System.out.println("Número : " + numero[i]);
        }
    }
    
}
