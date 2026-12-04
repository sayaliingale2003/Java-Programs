// Write a Java program to check eligibility based on percentage and income.

import java.util.*;
public class Q52{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("enter percentage and income");
  int percentage=sc.nextInt();
  int income=sc.nextInt();
  
  if(percentage>=75 && income<20000){
  System.out.println("Eligible");
  }else{
   System.out.println(" Not Eligible");
  }
  
  }
  }