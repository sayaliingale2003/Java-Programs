//Question 14 : Write a Java program to input the basic salary of an employee and calculate its Gross Salary according
 //to the following rules. 
 //Basic Salary <= 10000: HRA = 20 percent DA = 80 percent
// Basic Salary <= 20000: HRA = 25 percent DA = 90 percent 
//Basic Salary > 20000: HRA = 30 percent DA = 95 percent

import java.util.*;
public class Q14{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("enter basic Salary");
  double basicSalary=sc.nextInt();
  
   if(basicSalary<=10000){
   double HRA = basicSalary * 0.20;
   System.out.println("HRA:"+HRA);
   double DA = basicSalary * 0.80;
   System.out.println("DA:"+DA);
   
   double grossSalary = basicSalary-HRA-DA;
   
   System.out.println("Gross Salary="+grossSalary);
   
   }else if(basicSalary<=20000){
   double HRA = basicSalary * 0.25;
   System.out.println("HRA:"+HRA);
   double DA = basicSalary * 0.90;
   System.out.println("DA:"+DA);
   
   double grossSalary = basicSalary-HRA-DA;
   
   System.out.println("Gross Salary="+grossSalary);
   
   }else if(basicSalary>20000){
   double HRA = basicSalary * 0.30;
   System.out.println("HRA:"+HRA);
   double DA = basicSalary * 0.95;
   System.out.println("DA:"+DA);
   
   double grossSalary = basicSalary-HRA-DA;
   
   System.out.println("Gross Salary="+grossSalary);
   }else{
	   System.out.println("enter a valid number");
   }
   
   }
   }