/*
Question 10: Write a java program to count the number of digits in a number
*/


import java.util.*;
public class Q10{
  public static void main(String x[]){
  Scanner sc = new Scanner(System.in);
  
  System.out.println("Enter a number");
  int n= sc.nextInt();
  
  int sum=0;
  int count=0;
  while(n>0){
    int last = n%10;
	//sum += last;
	count++;	
	n = n/10;
	
	}
//	System.out.println("sum:"+ sum);
	System.out.println("count:"+ count);
	}
	}