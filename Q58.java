//Q58.Pooja would like to withdraw X $US from an ATM. The cash machine will only accept the transaction if X is a multiple of 5, 
//and Pooja's account balance has enough cash to perform the withdrawal transaction (including bank charges). For each successful 
//withdrawal the bank charges 0.50 $US.
//Calculate Pooja's account balance after an attempted transaction.
//Input
//Positive integer 0 < X <= 2000 - the amount of cash which Pooja wishes to withdraw.
//Nonnegative number 0<= Y <= 2000 with two digits of precision - Pooja's initial account balance.

import java.util.*;
public class Q58{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("enter the accBalance & amount to withdraw");
  
  double accBalance=sc.nextInt();
  double withdrawal=sc.nextInt();
  
  
  if(withdrawal%5==0){
  withdrawal= withdrawal+0.50;
  System.out.println("withdrawal:"+ withdrawal);
  double remainingBal= accBalance -  (withdrawal + 0.50);
  System.out.println("remainingBal :"+remainingBal);
  }else{
  System.out.println("Amount must be multiple of 5");
  }
  
  }
  }
  
  