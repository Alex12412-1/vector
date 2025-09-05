
package tarea4;

import java.util.Scanner;

public class EJERCICIO4 {

    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int [] numero = new int [11];
        int par=0, inm=0;
        System.out.println("INGRESE 5 NUMEROS POSITIVOS");
        for (int i = 0;i<10;i++)
        {
            System.out.print("Ingrese el número " + (i + 1) + ": ");
            numero[i] = sc.nextInt();
            if(numero[i]%2==0)
            {
                par++;
            }
            else
            {
                inm++;
            }
        }
        System.out.println("");
        System.out.println("CANTIDAD DE NUMEROS PARES : "+par);
        System.out.println("CANTIDAD DE NUMEROS IMPAR : "+inm);
    }
    
}
