//Question 39 : Write a Java program to input an alphabet and check whether it is a vowel or consonant.

import java.util.*;
public class Q39{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("enter a character");
  char ch=sc.next().charAt(0);
  
  ch = Character.toLowerCase(ch);
  
  if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u'){
  System.out.println("The alphabet is a vowel");
  }else{
  System.out.println("The alphabet is a consonant");
  }
  }
  }