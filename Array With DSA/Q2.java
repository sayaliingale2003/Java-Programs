/*
Question 2: Write a Java program to calculate the sum of all elements in an array.
*/

import java.util.*;
public class Q2{
  public static void main(String x[]){

  Scanner sc = new Scanner(System.in);
  System.out.println("Enter the no. of elements in array");
  int n=sc.nextInt();
  
  int arr[] = new int[n];
  int sum=0;
  for(int i=0;i<n;i++){
      arr[i]=sc.nextInt();
  }
  
  for(int i=0;i<n;i++){
      sum+=arr[i];
	  
  }
  System.out.println("Sum of arrays : " + sum);
  }
  }