
package tarea4;

import java.util.Scanner;

public class Tarea4 {

    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int [] numero = new int [5];
        System.out.println("INGRESE 5 NUMEROS POSITIVOS");
        for (int i = 0;i<5;i++)
        {
            System.out.print("Ingrese el número " + (i + 1) + ": ");
            numero[i] = sc.nextInt();
        }
        System.out.println("");
        System.out.println("LOS NUMEROS INGRESADOS SON ");
        for (int i = 0;i<5;i++)
        {
            System.out.println("Número " + (i + 1) + ": " + numero[i]);
        }
    }
    
}
