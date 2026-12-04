//Question 8 : Write a Java program to check whether a year is a leap year or not.


import java.util.*;
public class Q8{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("enter year");
  int year=sc.nextInt();

  String msg = (year%4==0) ? "year is a leap year" : "year is not a leap year";
  System.out.println(msg);
  
  }
  }
  