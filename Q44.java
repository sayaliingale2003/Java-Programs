//Question 44 : Write a Java program to calculate gross salary based on basic salary conditions.

import java.util.*;
public class Q44{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("Enter the basic salary:");
  double basicSalary=sc.nextDouble();
  
  
  double hra=0;
  double da=0;
  
  if(basicSalary<=10000){
    hra = basicSalary * 0.20;  //hra=20%
	da = basicSalary * 0.80;  //da=80%
	
	}else if(basicSalary<=20000){
    hra = basicSalary * 0.25;  //hra=25%
	da = basicSalary * 0.90;  //da=90%
	
	}else{
    hra = basicSalary * 0.30;  //hra=30%
	da = basicSalary * 0.95;  //da=95%
	
	}
	
	double grossSalary = basicSalary + hra + da;
	System.out.println("grossSalary:"+ grossSalary);
	
	System.out.println("basicSalary:"+ basicSalary);
	System.out.println("hra:"+ hra);
	
	System.out.println("da:"+ da);
	
	
	
	}
	}