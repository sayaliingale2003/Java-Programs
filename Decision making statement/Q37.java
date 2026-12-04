//Question 37: Write a Java program to compare two integers and determine whether the first number is greater than,
// smaller than, or equal to the second number.

import java.util.*;
public class Q37{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("Enter two integers");
  double a=sc.nextDouble();
  double b=sc.nextDouble();
  
  if(a<b){
  System.out.println("a is smaller than b");
  }else if(a>b){
  System.out.println("a is greater than b");
  }else {
  System.out.println("a is equals to b");
  }
  
  }
  }