//Question 38: Write a Java program to check whether a given month number is valid and display the corresponding season.
//The program checks the month number and maps it to a season as follows:
//December (12), January (1), February (2) : Winter
//March (3), April (4), May (5) : Spring
//June (6), July (7), August (8) : Summer
//September (9), October (10), November (11) : Autumn

import java.util.*;
public class Q38{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("Enter the month number");
  int monthNum=sc.nextInt();
  
  if(monthNum ==12 || monthNum ==1 || monthNum ==2){
  System.out.println("Winter");
  }
  else if(monthNum ==3 || monthNum ==4 || monthNum ==5){
  System.out.println("Spring");
  }
  else if(monthNum ==6 || monthNum ==7 || monthNum ==8){
  System.out.println("Summer");
  }
  else if(monthNum ==9 || monthNum ==10 || monthNum ==11){
  System.out.println("Autumn");
  }
  else{
  System.out.println("you entered wrong number");
  }
  
  }
  }