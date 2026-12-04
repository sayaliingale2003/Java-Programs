//Question 10 : Write a java program to input any character and check whether it is alphabet, digit or special character.

import java.util.*;
public class Q10{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("enter a character");
  char ch=sc.next().charAt(0);
  
  String msg = (ch>='a' && ch<='z' && ch>='A' && ch>='Z' ) ? "character is a alphabet" :
               (ch>'0' && ch<'9') ? "character is a digit " : "Character is special character";
  System.out.println(msg);
  
  }
  }