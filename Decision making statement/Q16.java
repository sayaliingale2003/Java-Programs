//Question 16 : Write a java program to find a minimum between three numbers.

import java.util.*;
public class Q16{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("enter 3 nums");
  int a = sc.nextInt();
  int b = sc.nextInt();
  int c = sc.nextInt();
  
  if(a<b && a<c){
  System.out.println("a is minimum");
  }else if(b<c){
  System.out.println("b is minimum");
  }else{
  System.out.println("c is minimum");
  }
  
  }
  }