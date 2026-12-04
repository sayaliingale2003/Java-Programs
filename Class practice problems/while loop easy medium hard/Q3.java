/*
Write a  program that takes an integer as input and prints its each digits in separate line reverse order using a while loop.
case 1:
-------
input :
	Enter a number : 1234
output : 
	4 3 2 1
*/

import java.util.*;
public class Q3{
  public static void main(String x[]){
  Scanner sc = new Scanner(System.in);
  
  System.out.println("Enter a num");
  int n = sc.nextInt();
  
  
  int rev=0;
  
  while(n>0){
  
    int last = n%10;
	rev = rev*10 + last;
	n=n/10;
	
	}
	System.out.println("Reverse="+ rev);
	
	}
	}