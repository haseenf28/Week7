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
public class recfact5 {
    public static double fact (double n){
        if (n==0|| n==1){
            return 1;
        }
        else{
            return n*fact (n-1);
        }
    }
    public static void main (String[] args){
        Scanner sc= new Scanner (System.in);
        System.out.println("Enter the number: ");
        double n = sc.nextDouble();
        double f = fact (n);
        System.out.println("The factorial is " +f);
}
}
