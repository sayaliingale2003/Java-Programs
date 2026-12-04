/*
Write a program to calculate the power of a base number raised to an exponent using a while loop. 
The program should take two inputs: the base and the exponent. If either the base or the exponent is zero or negative, 
the program should display the message "Invalid input...Please enter positive values" and terminate. Otherwise, 
the program should calculate and display the result as base^exponent = result.

Sample input  : Enter base: 2
                Enter exponent: -5
Sample output : Invalid input...Please enter positive values

*/

import java.util.*;
public class Q11{
  public static void main(String x[]){
  Scanner sc = new Scanner(System.in);
  
  System.out.println("Enter a base number");
  int base = sc.nextInt();
  System.out.println("Enter a exponent number");
  int exp = sc.nextInt();
  
  int i=1;
  int result=1;
  
  if(base ==0 || base<0 || exp==0 || exp<0){
	  System.out.println("Enter valid input...........");
	  break;
  }
  
  while(i<=exp){
	  result=result*base;
	  i++;
  }
  System.out.println("Result:"+result);
  }
  
}