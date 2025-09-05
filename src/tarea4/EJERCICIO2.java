
package tarea4;

import java.util.Scanner;

public class EJERCICIO2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int [] numero = new int[8];
        int num;
        String pre;
        System.out.println(" INGRESO DE NUMEROS");
        for (int i=0;i<8;i++)
        {
            System.out.print("ingrese el numerso "+ (i+1)+ ":");
            numero[i] = sc.nextInt();
        }
        System.out.println(" ");
        System.out.println("  BUSQUEDA DE NUMERO");
        do
        {
            System.out.print("QUE NUMERO DESEA VER : ");
            num=sc.nextInt();
            System.out.println("EL NUMERO EN LA POSICION "+num+" ES : "+numero[num-1]);
            System.out.println(" ");
            System.out.print("DESEA SEGUIR VIENDO NUMERSO : ");
            pre=sc.next().toUpperCase();
        }
        while(pre.equals("SI"));
        
    }
    
}
