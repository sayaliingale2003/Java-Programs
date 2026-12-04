//Question 2 : Write a Java program to check whether a triangle is valid or not.
//A triangle is valid if the sum of any two sides is greater than the third side.

import java.util.*;
public class Q2{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("enter sides of trianle");
  int s1=sc.nextInt();
  int s2=sc.nextInt();
  int s3=sc.nextInt();
  
  if(s1==s2 || s2==s3 || s1==s3){
   System.out.println("Triangle is valid");
   }else{
   System.out.println("Triangle is not valid");
   }
   
   }
   }

