//Question 4 : Write a Java program to check whether a number is positive, negative or zero.

import java.util.*;
public class Q4{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("enter a num");
  int num=sc.nextInt();
  
  
  String msg = (num>0) ? "number is positive" :
               (num==0)? "number is zero" : "number is negative";
  System.out.println(msg);
  
  //if(num>0){
  //System.out.println("number is positive");
 // }else if(num==0){
 // System.out.println("number is zero");
  //}else{
  //System.out.println("number is negative");
 // }
  
  }
}