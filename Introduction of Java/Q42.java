//Question 42 : Write a Java program to check whether a person is eligible to vote.

import java.util.*;
public class Q42{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("Enter age");
  int age=sc.nextInt();
  
  if(age>=18){
  System.out.println("person is eligible to vote");
  }else{
   System.out.println("person is not eligible to vote");
  }
  }
  }
  
  