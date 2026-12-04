//Question 41 : Write a Java program to find the maximum among three numbers.

import java.util.*;
public class  Q41{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("enter 3 digits");
  int d1=sc.nextInt();
  int d2=sc.nextInt();
  int d3=sc.nextInt();
  
  if(d1>d2 && d1>d3){
  System.out.println("d1:"+d1+ "is maximum");
  }else if(d2>d3 && d2>d1){
  System.out.println("d2:"+d2+ "is maximum");
  }else{
  System.out.println("d3:"+d3+ "is maximum");
  }
  }
  }