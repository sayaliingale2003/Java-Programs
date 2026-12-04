/*Write a C program that takes a student's grade (as a number between 0 and 100) as input and prints the corresponding grade (A, B, C,
 D, or F) using a switch statement.
Grading Criteria
Grade A: For scores between 90 and 100 (inclusive).
Grade B: For scores between 80 and 89 (inclusive).
Grade C: For scores between 70 and 79 (inclusive).
Grade D: For scores between 60 and 69 (inclusive).
Grade F: For scores below 60.
Sample Input:
	Enter Student Percentage : 85
Sample Output:
	Grade: B
	*/
	
	
import java.util.*;
public class Q1{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("Enter students percentage");
  int percentage = sc.nextInt();
  
  
  switch(percentage/10){
  
  case 10:
  case 9:
       System.out.println("Grade : A");
	   break;
  case 8:	   
       System.out.println("Grade : B");
	    break;
  case 7:	     
       System.out.println("Grade : C");
	    break;
  case 6:	     
       System.out.println("Grade : D");
 break;	   
  case 5:	     
       System.out.println("Grade : F");	   
	   
  }
  }
  }