/*
Question 6: Write a java program to find the sum of all natural numbers between 1 to n.
*/

import java.util.*;
public class Q6{
  public static void main(String x[]){
  Scanner sc = new Scanner(System.in);
  
  System.out.println("Enter a number");
  int n = sc.nextInt();
  
  int i=1;
  int sum=0;
  while(i<=n){
     sum += i;
	//System.out.println("sum="+ sum);
	   i++;
  }
System.out.println("sum="+ sum);
  
  }
  }