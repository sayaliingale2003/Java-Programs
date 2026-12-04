/*
Using While loop Write a program that reads two integers, N1 and N2, from the user.
The program should print all the numbers from N1 to N2 (inclusive) in a single line, 
separated by commas, in reverse order.
Example:  
Sample input : N1 = 10 , N2 = 1
Sample output : 10 9 8 7 6 5 4 3 2 1
*/


import java.util.*;
public class Q7{
  public static void main(String x[]){
  Scanner sc = new Scanner(System.in);
  
  System.out.println("Enter N1");
  int N1 = sc.nextInt();
  System.out.println("Enter N2");
  int N2 = sc.nextInt();
  
  int i = N2;
  while( i >= N1 ){
	  
     System.out.print(i);
	 
     if(i != N1){
         System.out.print(", ");
     }
	 
	 i--;
  }

 
  }
}
	 
	