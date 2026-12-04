/*
Question 20: Write a Java program to print all elements from an integer array that are greater than a given number.
*/

import  java.util.*;
public class Q20{
  public static void main(String x[]){
  Scanner sc = new Scanner(System.in);
  
  System.out.println("Enter size of array:");
  int n=sc.nextInt();
  
  int arr[]=new int[n];
  for(int i=0;i<n;i++){
	  arr[i]=sc.nextInt();
  }
  System.out.println("Enter a num for comparison");
  int num = sc.nextInt();
  
  System.out.println("nums greater than"+" "+num+" "+"are:");
  for(int i=0;i<n;i++){
	  if(arr[i]>num){
		  System.out.println(arr[i]);
		 // break;
	  }
  }
  
  }
}