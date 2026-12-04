//Question 35: Check whether a given employee is eligible for bonus:

//Input: Years of service and salary.
//Logic: If service > 5 years, give 5% bonus.
//Output: Display bonus amount or no bonus

import java.util.*;
public class Q35{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("Enter years of service and salary");
  double serviceYears=sc.nextDouble();
  double salary=sc.nextDouble();
  
  double bonus = salary * 0.05;
  double finalSalary = salary + bonus ;
  
  if (serviceYears>5){
  System.out.println("Your salary with 5% bonus is:" + finalSalary);
  }else{
  System.out.println("Your experience is lower than 5 years");
  System.out.println("Your salary without 5% bonus is:" + salary);
  }
  
  }
  }