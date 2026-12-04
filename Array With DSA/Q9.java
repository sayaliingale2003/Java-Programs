/*
Question 9: Write a java program to copy one array to another array.
*/

import java.util.*;
public class Q9{
  public static void main(String x[]){
  Scanner sc = new Scanner(System.in);
  
  System.out.println("Enter the size of array");
  int n = sc.nextInt();
  
  int arr[]=new int[n];
  int arr2[]=new int[n];
  for(int i=0;i<n;i++){
     arr[i] = sc.nextInt();
  }
  
  
  System.out.print("arr2=");
  for(int i=0;i<n;i++){
    arr2[i]=arr[i];
	System.out.print(arr[i]+",");
  }

  }
}