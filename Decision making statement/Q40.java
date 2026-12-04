//Question 40: Calculate commission based on sales amount:
//? Input: Sales amount
//? Logic:
//? Sales < 5000 ? 2% commission
//? Sales 5000–10000 ? 5% commission
//? Sales > 10000 ? 10% commission
//? Output: Display commission amount.

import java.util.*;
public class Q40{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);

  System.out.println("Enter sales amount");  
  double Sales=sc.nextDouble();
  
  if(Sales<5000){
  double commission= Sales * 0.02;
  System.out.println("your commission amount is:" + commission);
  }
  else if(Sales>=5000 && Sales<10000){
  double commission= Sales * 0.05;
  System.out.println("your commission amount is:" + commission);
  }
  else{
  double commission= Sales * 0.10;
  System.out.println("your commission amount is:" + commission);
  }
  
  }
  }