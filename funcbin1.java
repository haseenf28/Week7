/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;
import java.util.*;
/**
 *
 * @author HP
 */
public class funcbin1 {
    public static int binsearch (int a[], int key){
        int lb= 0;
        int ub= a.length -1;
        int mid = (ub +lb)/2;
        while (lb<=ub){
        if (key == a[mid]){
            return mid;
        }
        if (key > a[mid]){
            lb= mid+1;
        }
        else {
            ub = mid-1;
       }
      }
        return -1;
    }
    public static void main (String[] args){
        Scanner sc= new Scanner (System.in);
        System.out.println("Enter the size of the array");
        int n= sc.nextInt();
        System.out.println("Enter the sorted array elements");
        int[] a= new int [n];
        for (int i =0; i<n; i++){
            a[i]= sc.nextInt();
        }
        System.out.println("Enter the element to be found");
        int key = sc.nextInt();
        int place = binsearch (a,key);
        System.out.println("The element " +key+ " is found at index " + place);
    }
}
