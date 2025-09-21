/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.practice;

/**
 *
 * @author HP
 */
import java.util.*;
public class quicksort {
     static int partition (int a[], int st, int end){
         int idx= st-1;
         int pivot= a[end];
         for (int i=st; i<end; i++){
             if (a[i]<= pivot){
                 idx++;
                 int temp= a[i];
                 a[i]= a[idx];
                 a[idx]= a[i];
             }
         }
             idx++;
             int temp= a[idx];
             a[idx]= a[end];
             a[end] = temp;
         return idx;
     }
     
     static void quicks (int a[], int st, int end){
         if (st< end){
         int pvtIdx= partition (a,st,end);
         quicks(a, st, pvtIdx-1);
         quicks (a, pvtIdx+1, end);
         }
     }
     
     private static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
     
    public static void main (String [] args){
    Scanner sc = new Scanner (System.in);
        System.out.println("Enter the size of the array");
        int n= sc.nextInt();
    int a[]= new int [n];
        System.out.println("Enter array elements");
    for (int i=0; i<n; i++){
        a[i]= sc.nextInt();
    }
       quicks (a, 0, n-1);  
       printArray (a);
    }  
}
