//Question 38 : Write a Java program to check whether a given year is a leap year or not.

import java.util.*;
public class Q38{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("enter a year");
  int year=sc.nextInt();
  
  if(year%4==00 || year%400==0 && year%100!=0){
  System.out.println("Year is leap year");
  }else{
  System.out.println("Year not a leap year");
  }
  }
  }