/*
Question 22: Write a Java program to check whether two integer arrays are equal.
Two arrays are considered equal if:
Array1 = [10, 20, 30, 40]
Array2 = [10, 20, 30, 40]
*/

import java.util.*;
public class Q22{
  public static void main(String x[]){
	  Scanner sc=new Scanner(System.in);
	  
	  System.out.println("Enter size of array:");
	  int n=sc.nextInt();
	  int arr1[]=new int[n];
	  System.out.println("Enter size of array:");
	  int m=sc.nextInt();
	  int arr2[]=new int[m];
	  
	  System.out.println("Enter elements for array 1");
	  for(int i=0;i<n;i++){
		  arr1[i]=sc.nextInt();
	  }
	  
	  System.out.println("Enter elements for array 2");	  
	  for(int i=0;i<m;i++){
		  arr2[i]=sc.nextInt();
	  }
	  
	   if(n!=m){
	      System.out.println("Arrays are not equal");		   
			  return;
		  }
	  
	  boolean flag=true;
	  for(int i=0;i<n;i++){
		 
		   if(arr1[i]!=arr2[i]){
			  flag=false;
			  break;
			  
		  }
	
	  }
	  if(flag){
		  System.out.println("Arrays are equal");
	  }else{
		  System.out.println("Arrays are not equal");
		  
	  
	  }
	  
  }
}
	  
	  
	  
	  
	  
	  
	  
	  
	  
