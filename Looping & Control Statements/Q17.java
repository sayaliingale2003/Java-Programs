/*
Write a program to read one integer number from user and check it is Prime number or not using a while loop.
->it is a number that is not divisible by any other number except for 1 and itself.
Sample input  : Enter an integer: 5
Sample output : 5 is prime number.
Sample input  : Enter an integer: 6
Sample output : 6 is not prime number.
*/

import java.util.*;
public class Q17{
  public static void main(String x[]){
  Scanner sc = new Scanner(System.in);
  
  System.out.println("Enter a number");
  int n = sc.nextInt();
  
  boolean isPrime = true;
  
  if(n<=1){
	  isPrime = false;
  }else{
	  
    int i=2;
    while(i<=n/2){
    if(n%i==0){
		isPrime = false;
	 
	 break;
	  }
	  i++;
	 
}
}
if(isPrime){
	 System.out.println("number is prime");
}else{
	 System.out.println("number is not prime");
}
  }
}







