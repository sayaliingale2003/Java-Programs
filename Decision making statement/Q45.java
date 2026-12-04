//Question 45: Write a Java program to compare the prices of two cab services and find which cab service is cheaper.

import java.util.*;
public class Q45{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("enter prices of two cab services ");
  int price1 = sc.nextInt();
  int price2 = sc.nextInt();
  
  if(price1<price2){
  System.out.println("1st cab service is cheaper");
  }else{
  System.out.println("2nd cab service is cheaper");
  }
  
  }
  }