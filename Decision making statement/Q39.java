//Question 39: Write a Java program to check whether a student is eligible for scholarship.

//Conditions:
//Attendance >= 75 percent
//Marks >= 80  

import java.util.*;
public class Q39{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("Enter your attendance and marks");
  int attendance=sc.nextInt();
  int marks =sc.nextInt();
  
  if(attendance>=75 && marks>=80){
  System.out.println("You are eligible for scholarship");
  }else{
   System.out.println("You are not eligible for scholarship");
   }
   
   }
   }