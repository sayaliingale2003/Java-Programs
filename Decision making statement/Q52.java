//Question 52: Write a Java program using a switch case to input a month number (1-12) and 
//display the number of days in that month. Consider leap year for February.

import java.util.*;
public class Q52{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("Enter month(1-12):");
  int month = sc.nextInt();
  System.out.println("Enter year");
  int year  = sc.nextInt();
  int days;
  
  switch(month){
  case 1:  //jan
  case 3:   //mar
  case 5:   //may
  case 7:   //july
  case 8:   //aug
  case 10:   //oct
  case  12:   //dec
  days=31;
  break;
  
  case 4:  //april
  case 6:   //june
  case 9:   //sept
  case 11:   //nov
  days=30;
  break;
  
  case 2:
      if(year%4==0 || year%400==0 &&  year%100 != 0){
	  System.out.println("year is leap year");
	  days=29;
	  }else{
	   days=28;
	  }
  break;
  default:
  System.out.println("INVALID INPUT");
  return;
  }
  System.out.println("No. of days ="+ days);
  }
  }