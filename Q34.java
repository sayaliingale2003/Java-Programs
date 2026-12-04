//Question 34 : Write a Java program to check whether a number is positive, negative, or zero.

import java.util.*;
public class Q34{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("enter a num");
  float num=sc.nextFloat();
  
  if(num>0){
  System.out.println("num is positive");
  }else if(num<0){
  System.out.println("num is negative");
  }else{
  System.out.println("num is zero");
  }
  }
  }