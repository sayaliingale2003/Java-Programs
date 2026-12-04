/*
Write a C program that takes a character as input and checks if it is a vowel or a consonant using a switch statement. If the character is not a letter, print an appropriate message.

Sample Input:
	Enter a character: a
Sample Output:
	Vowel
*/

import java.util.*;
public class Q2{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("Enter a character");
  char ch = sc.next().charAt(0);
  
  
  switch(ch){
  case 'a':
          System.out.println("Vowel");
		  break;
  case 'e':
          System.out.println("Vowel");
		  break;
  case 'i':
          System.out.println("Vowel");
		  break;
  case 'o':
          System.out.println("Vowel");
		  break;
  case 'u':
          System.out.println("Vowel");
		  break;		  
  default:
         System.out.println("Consonant");  
		 
}

}
}
		 