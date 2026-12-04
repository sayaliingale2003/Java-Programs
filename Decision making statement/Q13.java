//Question 13 : Write a java program to accept two integers and check whether they are equal or not.

import java.util.*;
public class Q13{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("enter 2 nums");
  int a=sc.nextInt();
  int b=sc.nextInt();
  
  String msg = (a==b) ? "nums are equal" : "nums are not equal" ;
  System.out.println(msg);
  
  }
  }