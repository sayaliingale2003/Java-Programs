//Question 44: Calculate fine for library book return:
//? Input: Number of days late
//? Logic:
//? Up to 5 days ? ?2/day
//? 6–10 days ? ?3/day
//? 11–30 days ? ?5/day
//? More than 30 days ? Membership canceled + ?500 fine
//? Output: Total fine + membership status.

import java.util.*;
public class Q44{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("enter no. of days late");
  int lateDays= sc.nextInt();
  
  if(lateDays <5){
   System.out.println("Your membership status = Active");
   int fine = lateDays * 2;
   System.out.println("Your fine is="+ fine);
  }
  else if(lateDays>=5 && lateDays<=10){
   System.out.println("Your membership status = Active");
   int fine = lateDays * 3;
   System.out.println("Your fine is="+ fine); 
 }
 else if(lateDays>=11 && lateDays<=30){
  System.out.println("Your membership status = Active");
  int fine = lateDays * 5;
  System.out.println("Your fine is="+ fine); 
 }
else{
   int fine =500;
   System.out.println("Your membership is cancelled and " + " " + "Your fine is="+ fine);
   
  }
 
 }
 }