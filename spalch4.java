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
public class spalch4 {
    public static void main (String[] args){
        Scanner sc= new Scanner (System.in);
        System.out.println("Enter a string: ");
        String str = sc.next();
        for (int i=0; i<str.length(); i++){
            if (str.charAt(i)== str.charAt(str.length()-1-i)){
                System.out.println("The string is palindrome.");
                break;
            }
            else{
                System.out.println("The string is not palindrome.");
                break;
            }
        }
    }
}
