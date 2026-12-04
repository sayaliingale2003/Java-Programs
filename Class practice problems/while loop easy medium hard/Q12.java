/*
Write a program that prompts the user to enter two numbers, start and end, and then counts how many even and
odd numbers exist in the given range (inclusive). The program should use a while loop to iterate through the range.
Sample Input 1:
	Enter start number: 10
	Enter end number: 20
Sample Output 1:
	Even numbers: 6
	Odd numbers: 5
*/


import java.util.*;
public class Q12{
  public static void main(String x[]){
  Scanner sc = new Scanner(System.in);
  
  System.out.println("Enter two numbers");
  int N1 = sc.nextInt();
  int N2 = sc.nextInt();

  int evenCount=0;
  int oddCount=0;
  int i=N1;
  while(i>=0 && i>=N1 && i<=N2){
	  if(i%2==0){
		  
		  evenCount++;		
	  }else{
		  
		  oddCount++;		
	  }
       i++;	  	 
  }
         System.out.println("Even count:"+ evenCount);
		 System.out.println("Even count:"+ oddCount);
  }
}