/*
Question 8: Write a java program to find the sum of all odd numbers between 1-n
*/

import java.util.*;
public class Q8{
  public static void main(String x[]){
  Scanner sc = new Scanner(System.in);
  
  System.out.println("Enter a number");
  int n = sc.nextInt();
  
  int i=1;
  int sum=0;
  while(i<=n){
    if(i%2 != 0){
	sum += i;
	
	}
	i++;
	}
	System.out.println("sum:"+ sum);
	}
}