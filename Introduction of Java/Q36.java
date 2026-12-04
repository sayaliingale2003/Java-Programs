//Question 36 : Write a Java program to check whether a character is an alphabet or not.

import java.util.*;
public class Q36{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("enter a character");
  char ch=sc.next().charAt(0);
  
  if(ch>='A' && ch<='Z' || ch>='a' && ch<='z'){
  System.out.println("Character is an alphabet");
  }else{
  System.out.println("Character is not an alphabet");
  }
  }
  }