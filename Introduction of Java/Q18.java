import java.util.*;
public class Q18{
   public static void main(String x[]){
   Scanner sc=new Scanner(System.in);
   System.out.println("enter number of days:");
   int days=sc.nextInt();
   
   int months=days/30;
   int remainingDays= days/30==0 ? months : days%30;
   
   int year=days/365;
   int remainingMonths= days/365==0 ? year : months%365;
   
   System.out.println("no. of months:"+ months+"months" +" "+ remainingDays +"Days");
   System.out.println("no. of year:"+ year+"year"+" "+ remainingMonths+"months"+" " + remainingDays+"Days");
   
   
   }
   }