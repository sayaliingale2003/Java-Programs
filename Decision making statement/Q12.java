//Question 12 : Write a java program to read the age of a candidate and determine whether he is eligible to cast his/her own vote.

import java.util.*;
public class Q12{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("enter your age");
  int age=sc.nextInt();
  
  String msg = (age>=18) ? "person is eligible to vote" : "person is not eligible to vote" ;
  System.out.println(msg);
  
  }
  }