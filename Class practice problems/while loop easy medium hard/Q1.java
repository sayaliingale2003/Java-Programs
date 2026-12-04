/*
Write a program that asks the user to input an integer and count the digits and print the count of the digits.
Input : 
	Enter a number : 546
Output:
	Count of the digits is : 3
*/

import java.util.*;
public class Q1{
	public static void main(String x[]){
    Scanner sc = new Scanner(System.in);
	
	System.out.println("Enter a number");
	int n = sc.nextInt();
	
    int count=0;
	
	if(n==0){
			count=1;
		}else{
	while(n>0){
		
		n = n/10;
		count++;
	}
	}
	System.out.println("Count="+ count);
	}
}
