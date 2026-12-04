/*
Write a C program that takes a number and prints its multiplication table using a while loop.
Sample Input:
	Enter a number: 7
Sample Output:
7 x 1 = 7
7 x 2 = 14
7 x 3 = 21
.
.
7 x 9 = 63
7 x 10 = 70
*/


import java.util.*;
public class Q15{
  public static void main(String x[]){
  Scanner sc = new Scanner(System.in);
  
  System.out.println("Enter a number");
  int n = sc.nextInt();
  
  int i=1;
  while(i<=10){
     int multiple = i*n;
	 System.out.println(i + "*"+ n + "=" + multiple);
	 
	 i++;
	 }
	 
	 }
	 }