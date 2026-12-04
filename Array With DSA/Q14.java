/*
Question 14: Write a java program to remove duplicated values from arrays.
*/

import java.util.*;
public class Q14{
  public static void main(String x[]){
  Scanner sc = new Scanner(System.in);
  
  System.out.println("Enter size of array");
  int n=sc.nextInt();
  
  int arr[] = new int[n];  
  for(int i=0;i<n;i++){
     arr[i]=sc.nextInt();
  }
  
  System.out.println("After removing duplicate values:");
  for(int i=0;i<n;i++){
	  int j;
	  for(j=0;j<i;j++){
	  if(arr[i]==arr[j]){
		  break;
	  }
	  }
	  if(i==j){
		  System.out.println(arr[i]+" ");
	  }
  }
  
  }
}