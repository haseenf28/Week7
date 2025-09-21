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
public class fibrnr6 {
    public static int fibo (int n){
        if (n==0){
            return 0;
        }
        else if (n==1){
            return 1;
        }
        else{
        return fibo(n-1)+ fibo(n-2);
        }
    }
    public static void main (String[] args){
        Scanner sc= new Scanner (System.in);
        System.out.println("Enter the number of terms");
        int n = sc.nextInt();
        System.out.println("With Recursion");
        for (int i=0; i<= n; i++){
            System.out.print(fibo(i)+ " ");
        }
        System.out.println("");
        System.out.println("Without Recursion");
        int a= 0;
        int b= 1;
        for (int i=0; i<=n; i++){
            System.out.print(a+ " "); 
            int c = a+b;
            a=b;
            b=c;  
        }
    }
}
