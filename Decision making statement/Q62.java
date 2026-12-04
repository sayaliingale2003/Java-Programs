//Question 62: Write a menu-driven Java program using switch case to perform arithmetic operations.

//Menu:
//1. Addition
//2. Subtraction
//3. Multiplication
//4. Division

import java.util.*;
public class Q62{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("Enter your choice (1: Addition , 2: Subtraction, 3: Multiplication , 4: Division)");
  int choice=sc.nextInt();
  
  System.out.println("enter num 1");
  int num1=sc.nextInt();
  System.out.println("enter num 2");
  int num2=sc.nextInt();
  
  switch(choice){
  
  case 1:
        System.out.println(num1 + num2);
		break;
  case 2:
        System.out.println(num1 - num2);
		break;
  case 3:
        System.out.println(num1 * num2);
		break;
  case 4:
        System.out.println(num1 / num2);
		break;
  }
  
  }
  }