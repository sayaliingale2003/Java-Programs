//Question 7 : Write a Java program to input cost price and selling price of a product and check profit or loss.

import  java.util.*;
public class Q7{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("enter cost price and selling price");
  double costPrice=sc.nextDouble();
  double sellingPrice=sc.nextDouble();
  
  String msg = (costPrice<sellingPrice) ? "profit" : "loss" ;
  System.out.println(msg);
  
  }
  }
              