
//Question 27 : Write a Java program to toggle the case of an alphabet using ASCII values.
//Lowercase and uppercase letters differ by 32 in ASCII values.
//By adding or subtracting 32, the case of the alphabet can be changed.


import java.util.*;
public class Q27{
  public static void main(String x[]){
  Scanner sc= new Scanner(System.in);
  
  System.out.println("enter a character:");
  
  char ch=sc.next().charAt(0);
  int ascii=(int) ch;
  System.out.println(ascii);
  
  char toggledChar=ch;
  
   if (ch >= 65 && ch <= 90) {
            toggledChar = (char) (ch + 32); // Convert to lowercase
			int ascii1=toggledChar;
			System.out.println("ascii value after toggle:" + ascii1);
        } 
        // Check if the character is a lowercase letter (ASCII 97 to 122)
        else if (ch >= 97 && ch <= 122) {
            toggledChar = (char) (ch - 32); // Convert to uppercase
			int ascii1=toggledChar;
			System.out.println("ascii value after toggle:" + ascii1);
        } else {
			System.out.println("the character entered is not valid");
		}
		 System.out.println("Original Character: " + ch);
        System.out.println("Toggled Character: " + toggledChar);
  
  
  }
  }
  
  
  
  