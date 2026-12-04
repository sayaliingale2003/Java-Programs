/*Write a C program to find the previous multiple & next multiple of 100 of a given three digit number using if-else. 
if the number is 3 digit print invalid massage.
Case 1:
Sample input  : 234
Sample output : Previous multiple : 200
		next multiple : 300
		*/
		
import java.util.*;
public class Q8{
   public static void main(String x[]){
   Scanner sc=new Scanner(System.in);
   
   System.out.println("Enter a three-digit number");
   int num = sc.nextInt();
   
   int multiple;
   int lastDigit = num % 10;
   
   if( lastDigit < 5){
   multiple = ( num/100 ) * 100;
   System.out.println("previos multiple is" + multiple);
  
   }else{
   multiple = ( num/100 + 1) * 100;
   System.out.println("next multiple is" + multiple);
   
   }
   
   }
   }