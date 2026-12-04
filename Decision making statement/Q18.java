//Question 18 : Given a student’s score, print Pass if it’s 40 or above, otherwise print Fail.

import  java.util.*;
public class Q18{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("enter your score");
  int score=sc.nextInt();
  
  String msg = (score>=40) ? "pass" : "fail";
  System.out.println(msg);
  
  }
  }