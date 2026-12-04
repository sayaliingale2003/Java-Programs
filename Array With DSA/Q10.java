/*
Question 10: Write a program in java to delete an element at desired position from an array.
*/

import java.util.*;
public class Q10{
  public static void main(String x[]){
  Scanner sc = new Scanner(System.in);
  
  System.out.println("Enter the size of array:");
  int n=sc.nextInt();
  
  int arr[]=new int[n];
   for(int i=0;i<n;i++){
    arr[i] = sc.nextInt();
  }
  
  System.out.println("Enter the index of an element to delete");
  int index=sc.nextInt();
  
  System.out.println("arr:");
  int i=index;
  for(;i<n-1;i++){
    arr[i] = arr[i+1];
  }
  
  for( i=0;i<n-1;i++){
  System.out.print(arr[i]+" ");
  }
  }
  }