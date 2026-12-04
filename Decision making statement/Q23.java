//Question 23 : Write a java program to Check Number Is Spy Number or Not. 
//Example : A number is said to be a Spy number if the sum of all the digits is equal to the product of all digits.

import java.util.*;
public class Q21{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("enter a number");
  int num=sc.nextInt();
  
  int lastDigit = num%10;
  int midDigit = (num/10)%10;
  int firstDigit = num/100;

  int sum =lastDigit + midDigit + firstDigit ;
  System.out.println(sum);
  int product = lastDigit * midDigit * firstDigit ;
  System.out.println(product);
  
  if(sum==product){
  System.out.println("num is spy");
  }else{
  System.out.println("num is not spy");
  }
  }
  }
  