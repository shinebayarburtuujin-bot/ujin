package com.example;
import java.util.Scanner;
public class App 
{
    public static void main( String[] args )
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Кубийн талын уртыг оруулна уу: ");
        double side = sc.nextDouble();
        kub kub1 = new kub(side);
        kub kub2 = new kub(3.0);
        kub1.printInfo();
        kub2.printInfo();
        sc.close();
    }
}
