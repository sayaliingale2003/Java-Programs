/*
Question 16: Write a Java program to calculate the average of all elements present in an integer array.
*/

import java.util.*;
public class Q16{
  public static void main(String x[]){
  Scanner sc = new Scanner(System.in);
  
  System.out.println("Enter size of array:");
  int n=sc.nextInt();
  
  int arr[] = new int[n];
  for(int i=0;i<n;i++){
	  arr[i]=sc.nextInt();
  }
  
  System.out.println("Average of all elements is:");
  int sum=0;
  for(int i=0;i<n;i++){
	  sum+=arr[i];
	 
  }
  for(int i=0;i<n;i++){
	  System.out.println(sum/n);
	  break;
  }
  }
}
  