//Question 55 : Write a Java program to determine bonus based on performance rating.

import java.util.*;
public class Q55{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("enter your rating");
  int rating=sc.nextInt();
  
  String performance= (rating>=7 ) ? "employee will get 15%  bonus" :
                      (rating>=5 )  ? "employee will get 10% bonus" : "No Bonus";
   System.out.println(performance);

		
	}
	}