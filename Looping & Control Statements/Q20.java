/*
Write a program that takes a number as input from the user and determine whether the number is a neon number or not.
Develop it by using while loop.
A Neon number is a number where the sum of digits of square of the number is equal to the number itself.
9 is a Neon number . Its square is 9*9 = 81 and sum of the digits 8+1 = 9 .So both are equal.
*/

import java.util.*;
public class Q20{
  public static void main(String x[]){
  Scanner sc = new Scanner(System.in);
  
  System.out.println("Enter a number");
  int n = sc.nextInt();
  
  int last=0;
  int sum=0;
  int square = n*n;
  
  while(square>0){
	 
    last = square%10;
	sum = sum + last;
	square = square/10;
  }
	if(sum == n){
	System.out.println(n +" is neon number");
	}else{
		System.out.println(n +" is not neon number");
}

}
}
