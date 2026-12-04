/*
Write a program that calculates the sum of all multiples of 3 and 5 below a number N, where N is entered by the user.
Use a while loop to iterate through the numbers.
Sample Input:
	Enter N: 10
Sample Output:
	Sum of multiples of 3 and 5 below 10: 23
*/

import java.util.*;
public class Q13{
  public static void main(String x[]){
  Scanner sc = new Scanner(System.in);
  
  System.out.println("Enter a number");
  int n = sc.nextInt();
  
  int i = 1;
  int sum =0 ;
  while(i<n){
	  if( i%3==0 && i%5==0 ){
		  
		  sum = sum + i ;		 
	  }
	  i++;
  }
	  System.out.println("Sum of multiples of 3 and 5 below 10:"+ sum);
  
  }
  
}