//Question 22 : Write a Java program to find the first and
 //last digit of a three-digit number without using a loop.


public class Q22{
  public static void main(String x[]){
  int num=Integer.parseInt(x[0]);
  
  int firstDigit=num/100;
  System.out.printf("first digit is " + firstDigit);
  
  int lastDigit=(num%10);
  System.out.printf("last digit is %d\n", + lastDigit);
  }
  }