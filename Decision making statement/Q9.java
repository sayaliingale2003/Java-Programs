//Question 9 : Write a java program to input any alphabet and check whether it is vowel or consonant.

import java.util.*;
public class Q9{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("enter a character");
  char ch=sc.next().charAt(0);
  
  String msg = (ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u') ? "character is vowel" : "character is not vowel" ; 
  System.out.println(msg);
  
  }
  }
 