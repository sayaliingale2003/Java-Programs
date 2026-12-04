//Question 48 : Write a Java program to print Pass if marks are 40 or above, otherwise Fail.

import java.util.*;
public class Q48{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("enter marks");
  int marks=sc.nextInt();
  
  String msg = marks>=40 ? "student passed" : "student failed";
  System.out.println(msg);
  }
  }
  
  
  