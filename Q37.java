//Question 37 : Write a Java program to input cost price and selling price and determine profit or loss.

import java.util.*;
public class Q37{
  public static void main(String x[]){
  Scanner sc =new Scanner(System.in);
  
  System.out.println("enter cost price");
  float costPrice=sc.nextFloat();
  System.out.println("enter selling price");
  float sellingPrice=sc.nextFloat();
   
  float profit=sellingPrice-costPrice;
  float loss=costPrice-sellingPrice;
   
 
  if(sellingPrice>=costPrice){
	  System.out.println("profit is:"+ profit);
  }else{
	  System.out.println("loss is:"+ loss);
  }
  }
  
	  
}
   
  