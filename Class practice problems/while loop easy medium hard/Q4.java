/*
write a program to find the factorial of a given number. Take the input from the user.
Input as :
	Enter a number : 5
Output as :
	Factorial of 5 : 120 
*/

import java.util.*;
public class Q4{
  public static void main(String x[]){
  Scanner sc = new Scanner(System.in);
  
  System.out.println("Enter a num");
  int n = sc.nextInt();
  
  int fact=1;
  int i=1;
  while(i<=n){
   fact *= i; 
   i++;
   
   }
   System.out.println("Factorial is :"+ fact);
   }
   }
  