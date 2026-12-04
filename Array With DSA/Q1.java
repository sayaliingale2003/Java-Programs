/*
Question 1: Write a Java program to input an array & display it.
*/

import java.util.*;
public class Q1{
 public static void main(String x[]){
 
 Scanner sc = new Scanner(System.in);
 
 System.out.println("Enter n numbers in array");
 int n=sc.nextInt();
 
 int arr[] = new int[n];
 
 for(int i=0;i<n;i++){
	 arr[i] = sc.nextInt();

 }
 System.out.println("Array Elements are:");
 for(int i=0;i<n;i++){
	 System.out.print(arr[i]+ " ");
 }
 
 }
 }
 