//Write a Java program to input marks of five subjects: Physics, Chemistry, Biology, Mathematics, and Computer. 
//Calculate the percentage and display the grade according to the following rules.

import java.util.*;
public class Q27{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("Enter marks of subjects ");
  int math=sc.nextInt();
  int chem=sc.nextInt();
  int phy=sc.nextInt();
  int bio=sc.nextInt();
  int computer=sc.nextInt();
  
  int percentage=(math + chem+ computer+ phy + bio)/5;
  System.out.println("percentage="+ percentage);
  
  String msg = (percentage>=90) ? "Grade A" :
               (percentage>=80) ? "Grade B" :
			   (percentage>=70) ? "Grade C" :
			   (percentage>=60) ? "Grade D" :
			   (percentage>=40) ? "Grade E" : "Grade F" ;
			   
  System.out.println(msg);
  
  }
  }
  