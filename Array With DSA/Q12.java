/*
Question 12: Write a program in java to insert an element at desired position from an array.
*/

import java.util.*;
public class Q12{
  public static void main(String x[]){
  Scanner sc = new Scanner(System.in);
  
  System.out.println("Enter the size of an array:");
  int n=sc.nextInt();
  
  int arr[] = new int[n];
  for(int i=0;i<n;i++){
	  arr[i]=sc.nextInt();
  }
  
  System.out.println("Enter the index where you want to insert");
  int index = sc.nextInt();
  System.out.println("Enter the element to insert:");
  int element = sc.nextInt();
  
  for(int i=index ;i<index+1;i++){
	  arr[i]=element;
  }
  
  for(int i=0;i<n;i++){
	  System.out.println(arr[i]);
  }
  }
}