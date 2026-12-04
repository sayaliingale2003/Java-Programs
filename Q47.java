//Question 47 : Write a Java program to find the minimum among three numbers.

import java.util.*;
public class Q47{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("Enter three nums");
  int a=sc.nextInt();
  int b=sc.nextInt();
  int c=sc.nextInt();
  
  if(a<b && a<c){
  System.out.println("a="+a+" is minimum");
  }else if(b<c){
  System.out.println("b="+b+" is minimum");
  }else{
  System.out.println("c="+c+" is minimum");
  }
  
  
  
  
  }
  }