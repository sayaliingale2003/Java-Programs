//Question 23 : Write a Java program to calculate the sum of the first and last digit without using a loop.

import java.util.*;
public class Q23{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("enter a num:");
  int num=sc.nextInt();
  
  int firstDigit=num/100;
  int lastDigit=num%10;
  
  int sum=firstDigit+lastDigit;
  
   System.out.println("Sum of first & last digit is:" + sum);
  }
   }
 
  