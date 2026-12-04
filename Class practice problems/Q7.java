/*A company is organizing a sales competition between two sales representatives, Sales Rep A and Sales Rep B.
 The sales representative with the highest sales amount at the end of the month wins a bonus. 
Write a C program that takes the sales amounts of Sales Rep A and Sales Rep B as input and prints whether Sales Rep A has won, 
Sales Rep B has won using if-else. */

import java.util.*;
public class Q7{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("Enter Rep A sales amount");
  int RepA=sc.nextInt();
  System.out.println("Enter Rep B sales amount");
  int RepB=sc.nextInt();
  
  if(RepA > RepB){
     System.out.println("RepA has won bonus");
	 }else{
	  System.out.println("RepB has won bonus");
	 }
	 }
	 }