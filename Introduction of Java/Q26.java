//Question 26 : Write a Java program to check whether a number is a Spy number.
//spy num = sum of all digits = product of all digits
//123 = 1+2+3 = 6  1*2*3= 6 : 123 is a spy num

import java.util.*;
public class Q26{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("enter a number:");
   int num=sc.nextInt();
  
  int hundreds=num/100;
  System.out.println("hundreds digit is:"+ hundreds);
  int tens=(num/10)%10;
  System.out.println("tens digit  is:"+ tens);
  int units=num%10;
  System.out.println("units digit  is:"+ units);
   
   int sum=hundreds+tens+units;
    System.out.println("sum is:" + sum);
  int product=hundreds*tens*units;
    System.out.println("product is:" + product);
   
  if(sum==product){
	   System.out.println("num is spy");
   }else{
	    System.out.println("num is not spy");
	   
   }
  }
  }
  
  
  