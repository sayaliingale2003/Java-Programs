//Question 30 : Write a Java program to check whether a number is a multiple of both 3 and 5

import java.util.*;
public class Q30{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("enter a number");
  int num=sc.nextInt();
  
  if(num%3==0 && num%5==0){
  System.out.println("num is multiple of 3 & 5");
  }else if(num%3==0){
  System.out.println("num is multiple of 3 only");
 }else if(num%5==0){
 System.out.println("num is multiple of 5 only");
 }else{
	 System.out.println("num is not multiple of 3 & 5");
 }
 }
}