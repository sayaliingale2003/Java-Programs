//Write a java program to find all roots of a quadratic equation using if else. How to find all roots of a quadratic equation
// using if else in java programming.   D = (-a)^2 - 4(b)(-c);

import java.util.*;
public class Q28{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("enter 3 inputs");
  double a=sc.nextDouble();
  double b=sc.nextDouble();
  double c=sc.nextDouble();
  
  double d = Math.pow(-a,2) - 4*(b)*(-c);
  
  System.out.println("d="+d);
  
  if (d > 0) {
            double root1 = (-b + Math.sqrt(d)) / (2 * a);
            double root2 = (-b - Math.sqrt(d)) / (2 * a);

            System.out.println("Two real and distinct roots:");
            System.out.println("Root 1 = " + root1);
            System.out.println("Root 2 = " + root2);
        } 
        else if (d == 0) {
            double root = -b / (2 * a);

            System.out.println("Two equal real roots:");
            System.out.println("Root 1 = Root 2 = " + root);
        } 
        else {
            System.out.println("No real roots.");
        }
 
  
  }
  }
  
	
  
