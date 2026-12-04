/*
Question 4: Write a Java program to display even & odd index values from an array.
*/

import java.util.*;
public class Q4{
  public static void main(String x[]){
  
  Scanner sc = new Scanner(System.in);
  System.out.println("Enter the size of an array");
  int size = sc.nextInt();
  
  int arr[] = new int[size];
  for(int i=0;i<size;i++){
     arr[i]=sc.nextInt();
  }
  
  System.out.println("Index of even values :");
  for(int i=0;i<size;i++){
    if(arr[i]%2==0){
	   System.out.println(i+"  ");
	}
  }
  System.out.println("Index of odd values :");
  for(int i=0;i<size;i++){
    if(arr[i]%2!=0){
	   System.out.println(i+"  ");
	}
  }
  
  }
  }