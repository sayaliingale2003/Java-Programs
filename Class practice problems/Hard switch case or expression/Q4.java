/*
Que 4 :

1. Problem Statement:
Write a java program that takes a month number (1-12) as input from the user and prints the number of days in that month using a switch statement. 
If the user enters a number outside the range of 1-12, the program should display an error message.

2. Explanation:
You need to use a switch statement to handle different cases for each month.
For months with 31 days (January, March, May, July, August, October, December), display "31 days".
For months with 30 days (April, June, September, November), display "30 days".
For February (month 2), print "28 or 29 days (depending on leap year)" as February can have 28 or 29 days.
For any invalid month number (not between 1 and 12), print "Invalid month number!".

3. Additional Considerations:
The program should handle user input and validate it using a switch-case structure.
No need for a leap year calculation in this basic program, but mention that leap years affect February’s day count.


Sample input_1  : 3
Sample output_1 : 31 days

Sample input_2  : 2
Sample output_2 : 28 or 29 days (depending on leap year)

Sample input_3  : 11
Sample output_3 : 30 days

*/


import java.util.*;
public class Q4{
  public static void main(String x[]){
  Scanner sc = new Scanner(System.in);
  
  System.out.println("Enter the month");
  int month = sc.nextInt();
  
  switch(month){
  case 1:
  case 3:
  case 5:
  case 7:
  case 8:
  case 10:
  case 12:
        System.out.println("The month has 31 days");
		
		break;
  case 4:
  case 6:
  case 9:
  case 11:
       System.out.println("The month has 30 days");
		
		break;
		
  case 2:
      System.out.println("Enter the year");
	  int year = sc.nextInt();
	  
	  if( year % 4 == 0 || year % 400 == 0 && year % 100 != 0){
	  System.out.println("The month has 29 days");
	  }
	  else{
	  System.out.println("The month has 28 days");
	  }
	  break;
	  
  default:
     System.out.println("Invalid month entered");
  
  }
  
  }
}



/*
     USING SWITCH EXPRESSION
	 
	 import java.util.*;
	 public class Q4{
		 public static void main(String x[]){
	     Scanner sc = new Scanner(System.in);
		 
		 System.out.println("Enter the month in no.(1-12)");
		 int month = sc.nextInt();
		 
		 String msg = switch(month){
			 
			 case 1,3,5,7,8,10,12 -> "The month has 31 days";
			 case 4,6,9,11 -> "The month has 30 days";
			 case 2 -> {
				 
				 System.out.println("Enter the year");
				 int year = sc.nextInt();
				 if(year%4==0 || year%400==0 && year%100!=0){
					yield "The month has 29 days";
				 }else{
					 
					yield "The month has 28 days";
				 }
				 default -> "Please select valid month";
			 };
			 System.out.println(msg);
		 }
		 
		 }
	 }

*/