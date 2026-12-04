/*
Question 7: Write a java program to find the sum of all even numbers between 1 to n.
*/

import java.util.*;
public class Q7{
  public static void main(String x[]){
  Scanner sc = new Scanner(System.in);
  
  System.out.println("Enter a number");
  int n = sc.nextInt();
  
  int i=1;
  int sum=0;
  while(i<=n){
     if(i%2 == 0){
	 sum += i;
	
 }
  i++;
	 }
	 System.out.println("Sum of all even nums is="+ sum);
	 }
}