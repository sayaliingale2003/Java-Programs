//Question 35 : Write a Java program to check whether a number is divisible by both 5 and 11

import java.util.*;
public class Q35{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("enter a num");
  float num=sc.nextFloat();
  
  if(num%5==0 && num%11==0){
  System.out.println("num is divisible by both 5 & 11");
  }else if(num%5==0){
    System.out.println("num is divisible by 5 only");
	}else{
	  System.out.println("num is divisible by 11 only");
	  }
	  }
	  }