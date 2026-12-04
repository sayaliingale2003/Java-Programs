//Question 42: Employee salary hike based on performance and years of service:
//? Input: Basic salary, Years of service, Performance rating (1–5)
//? Logic:
//? If rating >= 4 and service > 5 yrs ? 20% hike
//? Else if rating >= 3 ? 10%
//? Else ? 5%
//? Output: New salary.

import java.util.*;
public class Q42{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("enter your salary");
  double salary=sc.nextDouble();
  System.out.println("enter your rating");
  double rating=sc.nextDouble();
  System.out.println("enter your Years Of Service ");
  double yearsOfService=sc.nextDouble();
  
  double hike;
  
  if(rating>=4 && yearsOfService>5){
   hike = salary + (salary * 0.20);
  }
  else if(rating>=3 && yearsOfService>5){
   hike = salary + (salary * 0.10);
  }
  else{
   hike = salary + (salary * 0.05);
  }
  
  System.out.println("New salary=" + hike);
  
  }
  }