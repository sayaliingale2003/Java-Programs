//Question 6 : Write a Java program to check whether a character is alphabetic or not.

import java.util.*;
public class Q6{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("enter a character");
  char ch=sc.next().charAt(0);
  
  String msg = (ch>='A'&& ch<='Z') ? "character is alphabet" : 
               (ch>='a'&& ch<='z') ? "character is alphabet" : "character is not alphabet";
			   
  System.out.println(msg);
  
  }
  }