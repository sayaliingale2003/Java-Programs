/*
Question 5: Write a Java program to count even & odd values from an array.
*/

import java.util.*;
public class Q5{
  public static void main(String x[]){
  
  Scanner sc = new Scanner(System.in);
  System.out.println("Enter size of array");
  int n=sc.nextInt();
  
  int arr[] = new int[n];
  
  for(int i=0;i<n;i++){
     arr[i]=sc.nextInt();
  }
  
  int evenCount=0;
  int oddCount=0;
  //System.out.println("Count of even values :");
  for(int i=0;i<n;i++){
    if(arr[i]%2==0){
	  evenCount++;
	  }else{
		oddCount++;	  
	  }
	  }
 System.out.println("Even count :"+evenCount);
 System.out.println("Odd count :"+oddCount);
 
  }
}