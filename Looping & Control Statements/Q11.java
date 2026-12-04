/*
Question 11: Write a java program to calculate the sum of digits in a number.
*/

import java.util.*;
public class Q11{
  public static void main(String x[]){
  Scanner sc = new Scanner(System.in);
  
  System.out.println("Enter a number");
  int n = sc.nextInt();
  
  int sum=0;
 
  while(n>0){
	  
     int last = n%10;
	 sum = sum + last;
	 n = n/10;
	  
	 }
	 System.out.println("sum:"+ sum);
	
	 }
	 
}