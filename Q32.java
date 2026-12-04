//Question 32 : Write a Java program to check whether a triangle is valid or not using its three angles.

import java.util.*;
public class Q32{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
   System.out.println("enter angles of an triangle");
   float A1=sc.nextFloat();
   float A2=sc.nextFloat();
   float A3=sc.nextFloat();
   
   if(A1+A2+A3==180){
   System.out.println("Triangle is valid");
   }else{
   System.out.println("Traingle is not valid");
   }
   }
   }
   
   