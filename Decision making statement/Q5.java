//Question 5 : Write a Java program to check whether a number is divisible by 5 and 11 or not.

import java.util.*;
public class Q5{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("enter a num");
  int num=sc.nextInt();
  
  String msg = (num%5==0 && num%11==0) ? "num is divisible by 5 & 11" : "num is not divisible by 5 & 11" ;
  System.out.println(msg);
  
  }
  }