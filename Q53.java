//Question 53 : Write a Java program to print the larger digit between first and last digit of a three-digit number.

import java.util.*;
public class Q53{
 public static void main(String x[]){
 Scanner sc=new Scanner(System.in);
 
 System.out.println("enter a num");
 int n=sc.nextInt();
 
 int firstDigit=n/100;
 System.out.println("firstDigit is:"+ firstDigit);
 int lastDigit=n%10;
 System.out.println("lastDigit is:"+ lastDigit);
 
 if(firstDigit>lastDigit){
	 System.out.println("firstDigit:"+firstDigit);
	 System.out.println("firstDigit is greater");
 }else{
	 System.out.println("lastDigit:"+lastDigit);
	 System.out.println("lastDigit is greater");
 }
 
 }
 }