//Question 47: Pooja would like to withdraw X $US from an ATM. 
//The cash machine will only accept the transaction if X is a multiple of 5, and Pooja's account balance has enough cash 
//to perform the withdrawal transaction (including bank charges). For each successful withdrawal the bank charges 0.50 $US.
//Calculate Pooja's account balance after an attempted transaction.
//Input
//Positive integer 0 < X <= 2000 - the amount of cash which Pooja wishes to withdraw. 
//Nonnegative number 0<= Y <= 2000 with two digits of precision - Pooja's initial account balance. Output
//Output the account balance after the attempted transaction, given as a number with two digits of precision.
// If there is not enough money in the account to complete the transaction, output the current bank balance.

import java.util.*;
public class Q47{
  public static void main(String x[]){
  Scanner sc= new Scanner(System.in);
  
  
  System.out.println("Enter current balance");
  double currBal = sc.nextDouble();
  System.out.println("Enter the amount to withdraw");
  double amtToWithdraw = sc.nextDouble();
  double charges = 0.50;
  
  if(currBal < amtToWithdraw){
	  System.out.println("you cannot withdraw money as balance is low");
	  System.out.println("your current balance is = " + currBal);
	  return;
  }
  
  if(amtToWithdraw % 5 ==0 && amtToWithdraw>=0){
	  System.out.println("you can withdraw the amount");
	  double amtAftercharges = amtToWithdraw * charges;
	  double availableBal = currBal - amtAftercharges;
	  System.out.println("Available balance after withdrawal="+availableBal);
	  
  }else{
	  	  System.out.println("you cannot withdraw the amount");  
  }
 
  
  }
}