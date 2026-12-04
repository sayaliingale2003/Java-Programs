/*Write a C program to find the maximum between two numbers using Switch statement.
Input :
	Enter two number : 5 9
output :
	9 is max
*/

import java.util.*;
public class Q6{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("Enter two nums");
  int num1 = sc.nextInt();
  int num2 = sc.nextInt();
  
  int result = (num1>num2) ? 1 : (num2>num1) ? 2 : 0;
  
  switch(result){
  
  case 1:
       System.out.println("num1 is greater than num2");
  break;
  
  case 2:
       System.out.println("num2 is greater than num1");
  break;
  
  case 0:
       System.out.println("both are equal");
  break;
  
  default:
      System.out.println("INVALID INPUT");
  }
  }
  }