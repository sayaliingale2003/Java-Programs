//Question 17 : Write a java program to find the maximum between two numbers.

import java.util.*;
public class Q17{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("enter two nums");
  int z = sc.nextInt();
  int y = sc.nextInt();
  
  String msg = (z>y) ? "z is maximum" : 
               (z==y) ? "both are equal" : "y is maximum" ;
  System.out.println(msg);
  
  }
  }