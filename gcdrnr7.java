/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

import java.util.Scanner;

/**
 *
 * @author HP
 */
public class gcdrnr7 {
    public static int gcd (int a, int b){
        if (a%b==0){
            return b;
        }
        else {
            return gcd (b, a%b);
        }
    }
    public static void main (String[] args){
        Scanner sc= new Scanner (System.in);
        System.out.println("Enter the 2 numbers:(First number is greater)");
        int a= sc.nextInt();
        int b = sc.nextInt();
        System.out.println("With Recursion:");
        int gcd= gcd(a,b);
        System.out.println("The gcd of the numbers is "+gcd);
        System.out.println("Without Recursion:");
        int r= a%b;
        while (r!=0){
            a=b;
            b=r;
            r=a%b;
        }
        System.out.println("The gcd of the numbers is "+b);
    }
}
