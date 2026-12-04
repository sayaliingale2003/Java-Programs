//Question 53: Create a Java program to simulate a simple calculator using a switch case.
// It should take two numbers and an operator (+, -, *, /, %) as input and perform the corresponding operation.

import java.util.*;
public class Q53{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("Enter operator(+ ,-, *, /, %)");
 char operator = sc.next().charAt(0);
 
  System.out.println("enter num 1");
  double num1 = sc.nextInt();
  System.out.println("enter num 2");
  double num2 = sc.nextInt();
  
  double result;
  
  switch(operator){
  
  case '+':
       result=num1 + num2;
	   break;
  case '-':
       result=num1 - num2;
	   break;
  case '*':
       result=num1 * num2;
	   break;
  case '/':
       result=num1 / num2;
	   break;
  case '%':
       result=num1 % num2;
	   break;
  default:
       System.out.println("INVALID INPUT"); 
	   return;
	   
  }
  System.out.println("result="+ result);
  
  }
}