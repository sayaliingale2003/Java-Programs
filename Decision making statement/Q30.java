//Question 30: Write a java program to enter month number between(1-12) and 
//print number of days in month using if else. How to print the number of days in a given month using if else in java programming

import java.util.*;
public class Q30{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("enter month");
  String month=sc.next();
  
  if(month.equalsIgnoreCase("January") ||
            month.equalsIgnoreCase("March") ||
            month.equalsIgnoreCase("May") ||
            month.equalsIgnoreCase("July") ||
            month.equalsIgnoreCase("August") ||
            month.equalsIgnoreCase("October") ||
            month.equalsIgnoreCase("December")){
				
  System.out.println(month + "has 31 days");
  }
  else if( month.equalsIgnoreCase("April") ||
            month.equalsIgnoreCase("June") ||
            month.equalsIgnoreCase("September") ||
            month.equalsIgnoreCase("November")){
				
  System.out.println(month + "has 30 days");
  }
  else if( month.equalsIgnoreCase("February")){
	  
  System.out.println(month + "has 28 or 29 days");
  }else{
	  System.out.println("You entered wrong month");
  }
  
  
  }
  }