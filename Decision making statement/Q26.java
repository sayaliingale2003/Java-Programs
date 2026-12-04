//Write a Java program to accept the height of a person in centimeters and categorize the person according to their height.

import java.util.*;
public class Q26{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("Enter your height");
  int height=sc.nextInt();
  
  if(height<150){
  System.out.println("The person is dwarf");
  
  }else if(height>=150 && height<165){
  System.out.println("The person is of average height");
  
  }else if(height>=165 && height<195){
  System.out.println("The person is taller");
  
  }else{
	System.out.println("The person is Tallest");
  }
  
  }
}