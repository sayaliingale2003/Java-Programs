//Question 40 : Write a Java program to check whether a character is an alphabet, digit, or special character.

import java.util.*;
public class Q40{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("enter a character");
  char ch=sc.next().charAt(0);
  
  
  if(ch>='A' && ch<='Z' || ch>='a' && ch<='z'){
  System.out.println(" character is alphabet");
  }else if(ch>='0' &&  ch<='9'){
  System.out.println(" character is digit ");
  }else{
  System.out.println(" character is special character ");
  
  }
  }
  }
  
  
  
  
  
  
  