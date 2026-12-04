//Question 49 : Given marks out of 100, print grade using nested ternary operators.

import java.util.*;
public class Q49{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("enter marks");
  int marks=sc.nextInt();
  
  String grade = (marks>=90) ? "Excellent" : 
                 (marks>=80) ? "Good" : 
                 (marks>=80) ? "Good" : 
                 (marks>=60) ? "Good" : "F";
  
  System.out.println("Marks:"+ marks);
  System.out.println("Grade:"+ grade);
  
  
  }
  }
  
  
  