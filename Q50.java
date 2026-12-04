//Question 50 : Write a Java program to check whether the absolute difference between two numbers is greater than 10.

import java.util.*;
public class Q50{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("enter two nums");
  int a=sc.nextInt();
  int b=sc.nextInt();
  int absoluteDiff= a-b;
  
  if(absoluteDiff > 10){
  System.out.println("absoluteDiff="+absoluteDiff+" "+ "difference is greater than 10");
  }else{
  System.out.println("absoluteDiff="+absoluteDiff+" "+"difference is less than 10");
  }
  
  }
  }