//Question 54 : Write a Java expression using arithmetic and assignment operators to calculate net salary.


import java.util.*;
public class Q54{
  public static void main (String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("enter basic  salary and tax");
  int basicSalary=sc.nextInt();
  int tax=sc.nextInt();
  
  int taxAmount= basicSalary*tax/100;
  System.out.println("taxAmount:"+taxAmount);
  
  int netSalary = basicSalary - taxAmount;
  System.out.println("netSalary="+ netSalary);
  
  
  }
  }