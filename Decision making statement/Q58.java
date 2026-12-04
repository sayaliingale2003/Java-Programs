//Question 58: Write a program to input an employee level (1-3) and display the salary range:
//? 1: Junior (20,000 - 30,000)
//? 2: Mid (31,000 - 50,000)
//? 3: Senior (51,000 - 80,000)

import java.util.*;
public class Q58{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("Enter an employee level (1.Junior, 2.Mid, 3.Senior)");
  int level = sc.nextInt();
  
  switch(level){
	  
	  case 1:
	       System.out.println("Junior : your salary range is (20,000 - 30,000)");
		   break;
	  case 2:
	       System.out.println("Mid : your salary range is (31,000 - 50,000)");
		   break;
      case 3:
	       System.out.println("Senior : your salary range is (51,000 - 80,000)");
		   break;		   
		   
	  default:
	       System.out.println("Enter valid range ");
  }
  
  }
}