/*
Question 7: Write a java program to display the reverse array.
*/

import java.util.*;
public class Q7{
  public static void main(String x[]){
  
  Scanner sc = new Scanner(System.in);
  System.out.println("Enter the size of array");
  int n = sc.nextInt();
  
  int arr[] = new int[n];
  for(int i=0;i<n;i++){
    arr[i]=sc.nextInt();
  }
  
  //before reverse
   System.out.println("Array before reverse:");
  for(int i=0;i<n;i++){
    System.out.println(arr[i]);
  }
  

System.out.println("Array after reverse:");
for(int i=0;i<n/2;i++){
	for( i=0;i<n-1;i++){
	int temp=arr[i];
	arr[i]=arr[n-i-1];
	arr[n-i-1]=temp;
	System.out.println(arr[i]);
}
}
}
}
