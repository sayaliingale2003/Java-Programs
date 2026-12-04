//Question 24 : Write a Java program to check whether a number is a Neon number or not.

//neon num is sum of square of that number is equal to that num itself  : 9 * 9 = 81 ; 8 + 1= 9

import java.util.*;
public class Q24{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("enter a num:");
  int num=sc.nextInt();
   
   int square=num*num;//
   System.out.println("square is :"+square);
   
   //if we want to use math.pow method then we have to typecast into int first and then use it
   //int sq=(int)Math.pow(num,2);
  // System.out.println("Typecast into int"+sq);
  //System.out.println("square is :"+sq);
   
    int firstDigit = square/10;
	System.out.println("firstDigit is:"+ firstDigit);
	int lastDigit = square%10;
	System.out.println("lastDigit is :"+lastDigit);
	
	int sum = firstDigit + lastDigit;
	System.out.println("sum is:"+ sum);
	
	if(sum==num){
	System.out.println("num is neon");
	}else{
	System.out.println("num is not neon");
	}
	}
	}
	