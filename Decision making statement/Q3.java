//Question 3 : Write a Java program to check whether a triangle is equilateral, isosceles or scalene.

import java.util.*;
public class Q3{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("enter sides of triangle");
  double s1=sc.nextDouble();
  double s2=sc.nextDouble();
  double s3=sc.nextDouble(); 
  
  if(s1==s2 && s1==s3 && s2==s3){
  System.out.println("triangle is equilateral");
  }else if(s1==s2 || s2==s3 || s1==s3){
  System.out.println("triangle is isosceles");
  }else{
  System.out.println("triangle is scalene");
  }
  
  }
  }