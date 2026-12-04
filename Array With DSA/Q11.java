/*
Question 11: Write a java program to give an array, find the second largest element.
*/

import java.util.*;
public class Q11{
  public static void main(String x[]){
  Scanner sc = new Scanner(System.in);
  
  System.out.println("Enter the size of an array");
  int n=sc.nextInt();
  
  int arr[] = new int[n];
  for(int i=0;i<n;i++){
	  arr[i]=sc.nextInt();
  }
  
  int max1=0;
  int max2=0;
  for(int i=0;i<n;i++){  
      if(arr[0]>arr[1]){
		  max1=arr[0];
		  max2=arr[1];
	  }else{
		  max1=arr[1];
		  max2=arr[0];
	  }
	  
  }

  for(int i=2;i<n;i++){
	  if(arr[i]>max1){
		  max2=max1;
		  max1=arr[i];
	  }
	  else if(arr[i]>max2){
		  max2=arr[i];
	  }
  }
  System.out.println("max2="+max2);
  
  }
}
  