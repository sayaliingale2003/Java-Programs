//Question 11 : Write a java program to find a maximum between three numbers.

import java.util.*;
public class Q11{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("enter 3 nums");
  int a=sc.nextInt();
  int b=sc.nextInt();
  int c=sc.nextInt();
  
  
  String msg = (a>b && a>c) ? " a is greater" :
                    (b>c) ? "b is greater" : "c is greater";
  System.out.println(msg);
  
  }
  }