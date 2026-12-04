/*
Question 6: Write a java program to search an element in an array , its element found or not.
*/

import java.util.*;
public class Q6{
  public static void main(String x[]){
  
  Scanner sc = new Scanner(System.in);
  System.out.println("Enter size of array");
  int n= sc.nextInt();
  
  int arr[] = new int[n];
  for(int i=0;i<n;i++){
      arr[i] = sc.nextInt();
  }
  
  System.out.println("Enter the element you want to find");
  int element = sc.nextInt();
  boolean found=false;
  
  for(int i=0;i<n;i++){ 
      if(element==arr[i]){
	  System.out.println("Element"+" "+element+" found at index"+" "+i);
	  found=true;
	  break;
	  }
  }
  	if(!found){
		 System.out.println("Element not found");

	}
	
  }
  }