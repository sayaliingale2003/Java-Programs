/*
Question 3: Write a Java program to display even & odd values from an array.
*/

import java.util.*;
public class Q3{
  public static void main(String x[]){
  
  Scanner sc = new Scanner(System.in);
  System.out.println("Enter no. of elements in array");
  int n=sc.nextInt();
 
  int arr[] = new int[n];
  for(int i=0;i<n;i++){
     arr[i] = sc.nextInt();
  }
  
  System.out.println("Even : ");
  for(int i=0;i<n;i++){
     if(arr[i]%2==0){
	   System.out.println(arr[i]+" ");
	 }
  }
  System.out.println("Odd : ");
  for(int i=0;i<n;i++){
     if(arr[i]%2!=0){
	   System.out.println(arr[i]+" ");
	 }
  }
  
  
  
  }
  }