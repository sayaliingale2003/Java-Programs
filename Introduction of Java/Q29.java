//Question 29 : Write a Java program to find quotient and remainder using arithmetic operators


import java.util.*;
public class Q29{
  public static void main(String x[]){
  Scanner sc = new Scanner(System.in);
  
  System.out.println("enter a dividend and divisor");
  int dividend = sc.nextInt();
  int divisor = sc.nextInt();
  
 int quotient = dividend/divisor;
 System.out.println("Quotienr is:"+ quotient);
 
 int remainder = dividend%divisor;
 System.out.println("Remainder is:"+remainder);
 
 }
 }