//Question 20 :Given a number,print Perfect Square if its square root is an integer, otherwise Not Perfect Square.

import  java.util.*;
public class Q20{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("enter a square");
  int square=sc.nextInt();
  
  double squareRoot=Math.sqrt(square);
  System.out.println("squareRoot is "+ squareRoot);
  
  if(squareRoot == (int) squareRoot){
	  System.out.println("perfect square");
  }else{
	  System.out.println("not perfect square");
  }
  
  
  }
  }