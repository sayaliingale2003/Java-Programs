//Question 51 : Write a Java program to find the middle value among three distinct integers using ternary operator.

import java.util.*;
public class Q51{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("enter three nums");
  int a=sc.nextInt();
  int b=sc.nextInt();
  int c=sc.nextInt();
  
  String midValue =(a>b && a>c) ? "c is mid value" : 
                          (b>c) ? "b is mid value" : "a is mid value"; 
										  
  
  System.out.println("midValue=" + midValue);
  
  
  }
}