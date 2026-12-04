//Question 25 : Write a Java program to check whether a number is palindrome or not.
import java.util.*;
public class Q25{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("enter a num:");
  int num=sc.nextInt();
 
  int hundreds=num/100;
  int tens=(num/10)%10;
  int units=num%10;
  
  int reverse=hundreds+tens*10+units*100;
  
  if(num==reverse){
  System.out.println("num is palindrome");
  }else{
  System.out.println("num is not palindrome");
  }
  }
}