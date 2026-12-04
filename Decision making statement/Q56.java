//Question 56: Write a program to input a character and check whether it is a vowel or consonant using a switch case.

import java.util.*;
public class Q56{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("Enter a character(a,e,i,o,u)");
  char ch=sc.next().charAt(0);
  
  switch(ch){
    
	case 'a':
	    System.out.println("character is vowel");
		break;
	case 'e':
	    System.out.println("character is vowel");
		break;
	case 'i':
	    System.out.println("character is vowel");
		break;
	case 'o':
	    System.out.println("character is vowel");
		break;
	case 'u':
	    System.out.println("character is vowel");
		break;
    default:
	    System.out.println("character is consonant");		
		
	}
}	
		
   
  }