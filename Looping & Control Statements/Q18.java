/*
Write C program to check given number is spy number or not using while loop and user defined function.
-> A spy number is a number where the sum of its digits equals the product of its digits.
For example :
1124 is a spy number, because the sum of its digits is 1+1+2+4=8 and the product of its digits is 1*1*2*4=8 is equal

case 1:
Sample input : 22

Sample Output : Is spy number 

*/

import java.util.*;
public class Q18{
  public static void main(String x[]){
  Scanner sc = new Scanner(System.in);
  
  System.out.println("Enter a number");
  int n = sc.nextInt();
  
  int sum=0;
  int product=1;
  int last=0;
  
  int i=0;
  while(n>0){
    last = n%10;
    sum = sum+last;
	product = product*last;
    n = n/10;
}
  
	if(sum == product){
	  System.out.println("Number is spy");
   }else{
   	  System.out.println("Number is not spy");

  }
 
}
}
   