//Question 21 : Write a java program to check whether a number is neon or not neon without using loop.
//A Neon Number is a number where the sum of the digits of its square is equal to the original number.


import java.util.*;
public class Q21{
	public static void main(String x[]){
	Scanner sc = new Scanner(System.in);
	
	System.out.println("enter a number");
	int num=sc.nextInt();
	
	int square=num * num;
	System.out.println(square);
	
    int firstDigit = square/10;
    int lastDigit = square%10;
	
	int sum =lastDigit + firstDigit ;
    System.out.println(sum);
	 
	if(sum==num){
	System.out.println("num is neon");
	}else{
    System.out.println("num is not neon");
	}
	 
	
    
	}
}




