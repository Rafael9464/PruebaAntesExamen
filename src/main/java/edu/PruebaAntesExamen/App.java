package edu.PruebaAntesExamen;

import java.util.Scanner;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        Scanner sc =new Scanner(System.in);
        System.out.println("Dame un numero: ");
        int num1=sc.nextInt();
        System.out.println("Dame un numero: ");
        int num2=sc.nextInt();
    
        int  total = num1+num2;
        System.out.println(total);
    }
}
