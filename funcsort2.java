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
public class funcsort2 {
    public static void sortarr(int a[], int size){
        for (int i =0; i< size; i++){
            for (int j =0; j< size-1-i ; j++){
                if (a[j]> a[j+1]){
                    int temp= a[j];
                    a[j]= a[j+1];
                    a[j+1]= temp;
                }
            }
        }
    }
    public static void main (String[] args){
        Scanner sc= new Scanner (System.in);
        System.out.println("Enter the size of the array");
        int size = sc.nextInt();
        int [] a= new int[size];
        System.out.println("Enter the array elements");
        for (int i = 0; i< size; i++){
            a[i]= sc.nextInt();
        }
        sortarr(a,size);
        System.out.println("Sorted Array");
        for (int i=0; i< size; i++){
            System.out.println(a[i]);
        }
}
}
