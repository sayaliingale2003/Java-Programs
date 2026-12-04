/*
Write a program to check the given number is a perfect number or not?
If a sum of the multiples of the number excluding the given number is same as the original 
number then we can say that number is a perfect number.
6 multiples are 1,2,3,6 : sum of multiples = 1+2+3 = 6
6 is a perfect number.
input :
	Enter a number : 28
output :
	28 is a perfect number.
*/

import java.util.*;
public class Q19{
  public static void main(String x[]){
  Scanner sc = new Scanner(System.in);
  
  System.out.println("Enter a number");
  int n = sc.nextInt();
  
  int i = 1;
  int sum = 0;
  while(i<n){
    if(n%i==0){
	  sum =sum +i;
	 
	  }
	 i++;
  }
	  if(sum == n){
	          System.out.println(n+" is a  perfect num");
	  }else{
	  	      System.out.println(n+" is not a perfect num");
	  }	  
  }

}
	  
  