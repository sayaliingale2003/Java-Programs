//Question 19 : Given a score out of 100, print Excellent (?90), Good (?75), Average (?50), 
//Poor (< 50) — using nested ternary operators.

import java.util.*;
public class Q19{
   public static void main(String x[]){
   Scanner sc=new Scanner(System.in);
   
   System.out.println("enter your score");
   int score=sc.nextInt();
   
   String msg = (score>=90) ? "Excellent" :
                (score>=75) ? "Good"      :
				(score>=50) ? "Average"   :  "Poor" ;
				
   System.out.println(msg);
   
   }
   }