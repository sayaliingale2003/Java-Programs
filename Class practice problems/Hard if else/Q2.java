/*
Que 2 :
--------

Imagine you are running a small shop selling various items like groceries, stationery, and household products. 
One day, you decided to sell 100 units of a particular item that you bought in bulk. 

Here is the information you have:
Cost Price (CP) per unit: ₹50
Selling Price (SP) per unit: ₹60
Using the Java program provided, calculate the total profit or loss you made from selling all 100 units of the item. 
Additionally, what would be the outcome if you had to reduce the selling price to ₹45 per unit due to a sudden
market drop?
Sample input 1:

Enter Cost Price (CP): ₹50
Enter Selling Price (SP): ₹60

Sample Output : 
Profit per unit = 10₹
Total Profit on 100 units = 1000₹
-----------------------------
Sample input 2:

Enter Cost Price (CP): ₹50
Enter Selling Price (SP): ₹45

Sample Output : 
Loss per unit = 5₹
Total Loss on 100 units = 500₹
*/


import java.util.*;

public class Q2{
   public static void main(String x[]){
   Scanner sc = new Scanner(System.in);
   
   
   System.out.println("Enter the cost price of an item");
   int cp = sc.nextInt();
   System.out.println("Enter the selling price of an item");
   int sp = sc.nextInt();
   int profit = sp - cp;
   System.out.println("Profit per unit is=" + profit);
   
 
   int cp2 = cp * 100;
   System.out.println("cost price of 100 item per unit= "+ cp2);
   int sp2 = sp * 100;
   System.out.println("selling price of 100 item per unit =" +sp2);
   
   int totalProfit;
   int totalLoss;
   
   if(cp2>sp2){
   totalLoss = cp2 - sp2;
   System.out.println("Total loss= " +totalLoss);
   }else if(sp2>cp2){
   totalProfit = sp2 - cp2;
   System.out.println("Total profit= " +totalProfit);
   }else{
   System.out.println("Both are similar");
   }
   
   
   
   }
   }
   
   
   