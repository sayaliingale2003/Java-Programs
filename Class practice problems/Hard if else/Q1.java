/*Que 1 : Rajesh bought an old TV for $3500. and Rajesh sold the TV for $7000, which includes a 5% VAT and a 10% tax on the selling price. 
-------  Calculate the net selling price by removing VAT and tax.
         Determine whether Rajesh made a profit or incurred a loss, and calculate the respective amount.

         Program Requirements:

         The program should read the cost price and the total selling price (including VAT and tax).
         The program should calculate the net selling price by removing VAT and tax.
         The program should compare the net selling price with the cost price to determine profit or loss.
         The program should display the amount of profit or loss.

Sample input  : Enter the cost price of the TV: 3500
                Enter the selling price of the TV (including VAT and tax): 7000
Sample output : You made a profit of 1956.52*/


import java.util.*;
public class Q1{
	
  public static void main(String x[]){
 
  Scanner sc = new Scanner(System.in);
  
  System.out.println("Enter cost price of TV");
  int costPrice = sc.nextInt();
  System.out.println("Enter selling price of TV");
  int sellingPrice = sc.nextInt();
  
  double VATandTax = 115.0/100;
  
  double totalSellingP = sellingPrice / VATandTax ;
  System.out.println("Total Selling Price="+ totalSellingP);
  
  double loss;
  double profit;
  
  if(costPrice > totalSellingP){
  loss = costPrice - totalSellingP;
  System.out.println("total loss is= "+ loss );
  }else if(totalSellingP > costPrice){
  profit = totalSellingP - costPrice ;
  System.out.println("total profit is= "+ profit );
  }else{
   System.out.println("No profit and loss");
  }
  
  }
  }