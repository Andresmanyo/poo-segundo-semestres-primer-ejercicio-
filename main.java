// Andres Felipe Cabezas Mnyoma 


package com.mycompany.mavenproject1;

import java.util.Scanner;

/**
 *
 * @author jocov
 */
public class Mavenproject1 {

    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);   
        
    int Pg=3, Pe=1, Pp=0, s;
    Pg=3;
    Pe=1;
    Pp=0;        
     String xx = "Total puntos  ";
     
        System.out.println("Ingrese Victorias");
        Pg = sc.nextInt();
        Pg= Pg* 3;
        
        System.out.println("Ingrese empates");
        Pe = sc.nextInt();
        Pe= Pe * 1;
        
        System.out.println("Ingrese derrotas");
        Pp = sc.nextInt();
        Pp= Pp*0;
        
        s = Pg + Pe + Pp;
        System.out.println(xx + s);
    }
}
