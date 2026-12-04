/*
Write a java program to add all the natural number from 1 to n. Ask the user to give n value and print the addition value.
Input as : 
	Enter n value : 10
Output as :
	Sum of the natural number from 1 to 10 : 55
*/

import java.util.*;
public class Q2{
  public static void main(String x[]){
  Scanner sc = new Scanner(System.in);
  
  System.out.println("Enter a number");
  int n = sc.nextInt();
  
  int i=1;
  int sum=0;
  while(i<=n){
   sum+=i;
   i++;
   }
   System.out.println("Sum:"+sum);
   }
   }