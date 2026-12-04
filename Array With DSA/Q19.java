/*
Question 19: Given an integer array, replace all the negative numbers in the array with 0 and print the updated array.
*/

import java.util.*;
public class Q19{
  public static void main(String x[]){
  Scanner sc = new Scanner(System.in);
  
  System.out.println("Enter size of array:");
  int n=sc.nextInt();
  
  int arr[]=new int[n];
  for(int i=0;i<n;i++){
	  arr[i]=sc.nextInt();
  }
  
  for(int i=0;i<n;i++){
	  if(arr[i]<0){
		  arr[i]=0;
		  //System.out.println(arr[i]);
	  }
  }
  
  System.out.println("Array after replacing negative values to zero:");
  for(int i=0;i<n;i++){
		  System.out.print(arr[i]+" ");
	  
  }
  
  }
}