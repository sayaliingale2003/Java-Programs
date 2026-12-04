/*
Question 5: Write a java program to print all odd numbers between 1 to 100.
*/

import java.util.*;
public class Q5{
  public static void main(String x[]){
  Scanner sc = new Scanner(System.in);
  
  System.out.println("Enter a number");
  int n = sc.nextInt();
  
  int i=1;
  while(i<=n){
  
     if(i%2 !=0){
    System.out.println(i);
	
   }
   i++;
   
   }
   }
}