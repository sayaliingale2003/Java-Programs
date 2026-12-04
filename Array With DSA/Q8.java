/*
Question 8: Write a java program to find missing elements in an array.
*/

import java.util.*;
public class Q8{
  public static void main(String x[]){
  
  Scanner sc = new Scanner(System.in);
  System.out.println("Enter size of array:");
  int n = sc.nextInt();
  
  int arr[]= new int[n];
  
  System.out.println("Elements in array:");
  for(int i=0;i<n;i++){
     arr[i]=sc.nextInt();
	 
  }
  int num=1;
  System.out.println("Missing no. are:");
   for(int i=0;i<n;i++){
	   if(num!=arr[i]){
	   System.out.print(num+" ");
	   i--;
   }
   num++;
  }
}
}
  