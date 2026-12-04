/*
Write a C program to check the number is even or odd by using Switch Case.

Input :
	Enter a number : 5 
output :
	Odd
*/

import java.util.*;
public class Q5{
  public static void main(String x[]){
  Scanner sc = new Scanner(System.in);
  
  System.out.println("Enter a number");
  int num = sc.nextInt();
  
  int result = (num%2==0) ? 1 : 2;
  
  switch(result){
  
  case 1:
	   System.out.println("Even");
	   break;
  case 2:
       System.out.println("Odd");
	   break;
	   
  }
  }
}