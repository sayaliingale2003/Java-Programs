//Question 63: Write a menu-driven Java program using switch case.

//Menu:
//1. Check whether a number is positive, negative, or zero.
//2. Check whether a number is even or odd.
//3. Find the maximum number between two numbers.

import java.util.*;
public class Q63{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("Choice (1: Check whether a number is positive, negative, or zero , 2: Check whether a number is even or odd, 3: Find the maximum number between two numbers. )");
  System.out.println("Enter your choice");
  int choice = sc.nextInt();
  
  int num;
  
  switch(choice){
  
  case 1:
          System.out.println("Enter a num");
          num = sc.nextInt();
         if(num>0){
		   System.out.println(" number is positive");

		 }else if(num<0){
		   System.out.println("number is negative");

		 }else{
		   System.out.println(" number is zero");

		 }
		 break;
		 
  case 2:
         System.out.println("Enter a num");
          num = sc.nextInt();
         if(num%2==0){
		   System.out.println(" number is even");

		 }else{
		   System.out.println(" number is odd");

		 }
		 break;

   case 3:
         System.out.println(" enter number 1");
         int num1 = sc.nextInt();
         System.out.println(" enter number 2");
         int num2 = sc.nextInt();

         if(num1>num2){
		   System.out.println(" num1 is greater");

		 }else{
		   System.out.println(" num2 is greater");

		 }	
		 break;

   default:
         System.out.println(" INVALID CASE");
         
  		 
  }
  
  
  }
  }