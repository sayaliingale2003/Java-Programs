//Question 24 : Write a java program to check whether a character is uppercase or lowercase alphabet.

import java.util.*;
public class Q24{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("enter a character");
  char ch=sc.next().charAt(0);
  
  if(ch>='a' && ch<='z'){
  System.out.println("Character is lowercase");
  }else if(ch>='A' && ch<='Z'){
  System.out.println("Character is uppercase");
  }else{
  System.out.println("Character is not an alphabet");
  }
  
  }
  }