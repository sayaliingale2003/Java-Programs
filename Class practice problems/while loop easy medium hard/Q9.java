/*
Write a program that converts a given integer into its corresponding word representation for each digit. 
The program should take an integer as input and output each digit of the number in words, separated by spaces.
Sample input  : 1256
Sample output : one two five six
*/


import java.util.*;
public class Q9{
  public static void main(String x[]){
  Scanner sc = new Scanner(System.in);
  
  System.out.println("Enter a number");
  int n = sc.nextInt();
  
  
  int rev=0;
  while(n!=0){
       int last = n%10;
	   rev = rev*10 + last;
	   n =n/10;
  }
  
  while(rev!=0){
	 int last = rev%10;
	   
	 switch(last){
	        case 0:
			System.out.print(" Zero");
			break;
			case 1:
			System.out.print(" One");
			break;
			case 2:
			System.out.print(" Two");
			break;
			case 3:
			System.out.print(" Three");
			break;
			case 4:
			System.out.print(" Four");
			break;
			case 5:
			System.out.print(" Five");
			break;
			case 6:
			System.out.print(" Six");
			break;
			case 7:
			System.out.print(" Seven");
			break;
			case 8:
			System.out.print(" Eight");
			break;
			case 9:
			System.out.print(" Nine");
			break;
	 
	 }
	 rev = rev/10;
  
  }
  }
}