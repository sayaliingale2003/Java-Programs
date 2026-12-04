/*
Question 9: Write a java program to print a multiplication table of any number.
*/

import java.util.*;
public class Q9{
  public static void main(String x[]){
  Scanner sc = new Scanner(System.in);
  
  System.out.println("Enter a num");
  int n = sc.nextInt();
  
  int i=1;
  int t;
  while(i<=10){
   t =  i * n;
   System.out.println(n + "*" + i + "=" + t);
   i++;
   }
   
   }
   
   }
   
   
 