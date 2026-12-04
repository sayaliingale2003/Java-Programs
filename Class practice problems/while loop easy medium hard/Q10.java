/*
Write a program to find the Maximum digit in a given integer number. 
For example, if the input number is 153830, the output should be 8 since 8 is the highest digit in the number.
Sample input : 153830
Sample Output : 8 is highest digit in the number.
*/

import java.util.*;
public class Q10{
  public static void main(String x[]){
  Scanner sc = new Scanner(System.in);
  
  System.out.println("Enter a number");
  int n = sc.nextInt();
  
  int max=0;
  
  while(n!=0){
	  
	  int last = n%10;
	  
	  if(last > max){
		  
		  max=last;
		  System.out.println("Max:"+ max);
	  }
	  n = n/10;
  }
 
  }
}