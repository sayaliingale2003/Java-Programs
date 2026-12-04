//Question 33 : Write a Java program to check whether a triangle is equilateral, isosceles, or scalene

import java.util.*;
public class Q33{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
   
   float side1=sc.nextFloat();
   float side2=sc.nextFloat();
   float side3=sc.nextFloat();
  
   
   if(side1==side2 && side2==side3){
   System.out.println("Triangle is equilateral");
   }else if(side1==side2 || side2==side3 || side1==side3){
   System.out.println("Triangle is isosceles");
   }else{
   System.out.println("Triangle is scalene");
   }
   }
   }
   