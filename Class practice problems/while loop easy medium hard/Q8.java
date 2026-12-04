/*
Write a program to find the Maximum digit in a given integer number. 
For example, if the input number is 153830, the output should be 8 since 8 is the highest digit in the number.
Sample input : 153830
Sample Output : 8 is highest digit in the number.
*/

import java.util.*;
public class Q8{
  public static void main(String x[]){
  Scanner sc = new Scanner(System.in);
  
  System.out.println("Enter a number");
  int n = sc.nextInt();
  
  int max=0;
  
  while(n>0){
	  
       int digit = n%10;
	 
	 if(digit>max){
		 max=digit;
	 
	 }
	 
	n=n/10;
	 
	 }
	 System.out.println("max digitis:"+max);
	 }
	 }
	 
	 
	 
	 
	 
	/* import java.util.*;
public class MaxDigit{
  public static void main(String x[]){
    Scanner sc = new Scanner(System.in);
    
    System.out.print("Enter a number: ");
    int n = sc.nextInt();
    
    int max = 0;
    n = Math.abs(n); // to handle negative numbers
    
    if(n == 0) max = 0;
    
    while(n > 0){
        int digit = n % 10;
        if(digit > max){
            max = digit;
        }
        n = n / 10;
    }
    System.out.println("Maximum digit is: " + max);
    sc.close();
  }
}
	 
	*/ 
