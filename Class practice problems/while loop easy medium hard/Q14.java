/*
Write a program that takes an integer N from the user and displays the square of all numbers from 1 to N 
using a while loop.
Sample Input:
	Enter a number: 4
Sample Output:
	1 4 9 16
*/


import java.util.*;
public class Q14{
  public static void main(String x[]){
  Scanner sc = new Scanner(System.in);
  
  System.out.println("Enter a number");
  int n = sc.nextInt();
  
  
  int i=1;
  
  while(i<=n){
	  
	  int square = i*i;
	  System.out.println(square);
	  i++;
	  
  }
 
  }
}