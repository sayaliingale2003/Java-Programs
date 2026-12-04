/*
Question 13: Write a java program to display only non-zero values from an array.
*/

import java.util.*;
public class Q13{
  public static void main(String x[]){
  Scanner sc = new Scanner(System.in);
  
  System.out.println("Enter the size of an array");
  int n=sc.nextInt();
  
  int arr[] = new int[n];
  for(int i=0;i<n;i++){
	  arr[i]=sc.nextInt();
  }
  
  System.out.println("Non-zero values are:");
  for(int i=0;i<n;i++){
	  if(arr[i]>0){
		  System.out.println(arr[i]+" ");
  }
  }
  
  
  }
}