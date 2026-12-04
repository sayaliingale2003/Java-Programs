/*
Question 18: Write a Java program to check whether a given array is empty or not.
*/

import java.util.*;
public class Q18{
  public static void main(String x[]){
  Scanner sc = new Scanner(System.in);
  
  System.out.println("Enter size of array");
  int n=sc.nextInt();
  
  int arr[]=new int[n];
  for(int i=0;i<n;i++){
	 arr[i]=sc.nextInt();
  }
  
	  if(arr.length==0){
		  System.out.println("empty");
	  }else{
		  System.out.println("Not empty");
		  
	  }
  
  
  }
}