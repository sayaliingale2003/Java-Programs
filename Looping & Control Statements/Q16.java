/*
Write a C program to check whether a given integer is a palindrome using a while loop. 
- A number is considered a palindrome if the reverse of the number is equal to the original number 
-The program should prompt the user to enter an integer, reverse the number, and then compare it to the
original number to determine if it is a palindrome.
Sample input  : Enter an integer: 121
Sample output : 121 is palindrome number.
Sample input  : Enter an integer: 1121 
Sample output : 1121 is not palindrome number.
*/

import java.util.*;
public class Q16{
  public static void main(String x[]){
  Scanner sc = new Scanner(System.in);
  
  System.out.println("Enter a number");
  int n = sc.nextInt();
  
  int last=0;
  int rev=0;
  int original =n;
  
  while(n>0){
    last = n%10;
	rev = rev *10 + last;
	//System.out.println("rev:"+ rev);
	n=n/10;
	
	
}
if(original==rev){
	  System.out.println("Number is palindrome");
	  }else{
	  	  System.out.println("Number is not palindrome");

}
}

}