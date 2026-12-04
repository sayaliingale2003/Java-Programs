//Question 43 : Write a Java program to accept two integers and check whether they are equal.

import java.util.*;
public class Q43{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("enter two integers");
  int a=sc.nextInt();
  int b=sc.nextInt();
  
  if(a==b){
  System.out.println("both are equal");
  }else{
  System.out.println("both are not equal");
  }
  }
  }