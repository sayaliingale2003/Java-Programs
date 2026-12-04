//Question 1 : Write a Java program to check whether a number is even or odd

import java.util.*;
public class Q1{
	public static void main(String x[]){
     Scanner sc=new Scanner(System.in);
	 
	 System.out.println("enter a num");
	 int a=sc.nextInt();
	 
	 if(a % 2 == 0){
		 System.out.println("number is even");
	 }else{
		  System.out.println("number is not even");
	 }
	}
}