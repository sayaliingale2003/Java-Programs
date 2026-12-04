/*
Question 17: Write a Java program to count the number of even and odd elements present in a given integer array.
*/

import  java.util.*;
public class Q17{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("Enter size of array:");
  int n=sc.nextInt();
  
  int arr[]=new int[n];
  for(int i=0;i<n;i++){
	  arr[i]=sc.nextInt();
  }
  
  int evenCount=0;
  int oddCount=0;
  for(int i=0;i<n;i++){
	  if(arr[i]%2==0){
		  evenCount++;
	  }else{
		  oddCount++;
	  }
  }
  
  for(int i=0;i<n;i++){
	  System.out.println("even count="+evenCount);
	  System.out.println("even count="+oddCount);
	  break;
	  
  }
  
  }
}