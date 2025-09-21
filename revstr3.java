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
public class revstr3 {
    public static void main (String[] args){
        Scanner sc= new Scanner (System.in);
        System.out.println("Enter the string to be reversed: ");
        String str= sc.next();
        String s= "";
        for(int i=0; i<str.length(); i++){
            char c = str.charAt(i);
            s = c + s;
        }
        System.out.println("The reversed string is " +s);
    }
}
