/*
Que 7 :
Title: Interactive Tea Stall Experience
Introduction:

Imagine strolling down a charming street, enticed by the inviting aroma of freshly brewed beverages.
You arrive at a cozy tea stall, greeted by a friendly attendant. Prepare for an interactive journey through the Tea Stall Counter!

Scenario:

Welcome and Menu:
You enter the tea stall, warmly welcomed by the attendant:

Attendant: "Welcome to our Tea Stall Counter! Our menu:"
Tea --------------------- Rs. 10
Coffee ------------------ Rs. 20
Cold coffee ------------- Rs. 50
Exit

Attendant: "Choose by entering a number (1-4):"

[User enters choice]

Customize Order:
Based on your choice, the attendant guides you:

[If choice is 1:]
Attendant: "How many cups of refreshing tea?"

[If choice is 2:]
Attendant: "How many cups of aromatic coffee?"

[If choice is 3:]
Attendant: "How many cups of chilled cold coffee?"

[User enters quantity]
Total and Payment:
The attendant shares your order total and awaits payment:

Attendant: "Total for [quantity] cup(s): Rs. [total_price]."

Attendant: "Enter your payment amount: Rs."

[User enters amount_paid]

Attendant: "Change: Rs. [change]."

Continuation or Farewell:
Choose to explore more or conclude your visit:
Attendant: "Explore more or finalize? (Type 'Y' for Yes or 'N' for No):"

[User enters order_again]
[Ifuser wants to continue:]
Attendant: "Certainly, let's explore."
[If user doesn't want to continue:]
Attendant: "Thank you for visiting! We look forward to serving you again soon!"

*/


import java.util.*;
public class Q7{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("Welcome to our Tea Stall Counter! Our menu:");
  System.out.println("1.Tea");
  System.out.println("2.Coffee");
  System.out.println("3.Cold Coffee");
  System.out.println("4.Exit");
  
  System.out.println("Enter your choice");
  int choice = sc.nextInt();
  
  int teaPrice=20;
  int coffeePrice=25;
  int coldCoffeePrice=35;
  
  int quantity;
  int total_price;
  
  if(choice == 1){
  System.out.println("How many cups of refreshing tea?");
  quantity=sc.nextInt();
  System.out.println("Quantity="+ quantity);
  total_price = quantity * teaPrice; 
  System.out.println("Total for"+ quantity+" cup(s): Rs." +total_price);
  System.out.println("Enter your payment amount: Rs.");
  int amount = sc.nextInt();
   if(amount > total_price){
     int change = amount - total_price;
	 System.out.println("Your change is : "+ change);
   }else{
   System.out.println("You have given the exact amount");
   }
   
   System.out.println("Choose to Explore or Conclude your visit");
   System.out.println("Explore more or finalize? (Type 'Y' for Yes or 'N' for No):");
   char choice2 = sc.next().charAt(0);
   if(choice2 == 'Y' || choice2 == 'y'){
   System.out.println("Certainly, let's explore.");
   
   }else{
   System.out.println("Thank you for visiting! We look forward to serving you again soon!");
   }
  }
  else if(choice == 2){
  System.out.println("How many cups of aromatic coffee?");
  quantity=sc.nextInt();
  System.out.println("Quantity="+ quantity);
  total_price = quantity * coffeePrice; 
  System.out.println("Total for"+ quantity+" cup(s): Rs."+ total_price);
  System.out.println("Enter your payment amount: Rs.");
  int amount = sc.nextInt();
   if(amount != total_price){
     int change = amount - total_price;
	 System.out.println("Your change is : "+ change);
   }else{
   System.out.println("You have given the exact amount");
   }
   
   System.out.println("Choose to Explore or Conclude your visit");
   System.out.println("Explore more or finalize? (Type 'Y' for Yes or 'N' for No):");
   char choice2 = sc.next().charAt(0);
   if(choice2 == 'Y' || choice2 == 'y'){
   System.out.println("Certainly, let's explore.");
   
   }else{
   System.out.println("Thank you for visiting! We look forward to serving you again soon!");
   }
  }
  
  
  else if(choice == 3){
  System.out.println("How many cups of chilled cold coffee?");
  quantity=sc.nextInt();
  System.out.println("Quantity="+ quantity);
  total_price = quantity * coldCoffeePrice; 
  System.out.println("Total for"+ quantity+" cup(s): Rs."+ total_price);
  System.out.println("Enter your payment amount: Rs.");
  int amount = sc.nextInt();
   if(amount != total_price){
     int change = amount - total_price;
	 System.out.println("Your change is : "+ change);
   }else{
   System.out.println("You have given the exact amount");
   }
   
   System.out.println("Choose to Explore or Conclude your visit");
   System.out.println("Explore more or finalize? (Type 'Y' for Yes or 'N' for No):");
    char choice2 = sc.next().charAt(0);
   if(choice2 == 'Y' || choice2 == 'y'){
   System.out.println("Certainly, let's explore.");
   
   }else{
   System.out.println("Thank you for visiting! We look forward to serving you again soon!");
   }
  }
  
  
  else{
  System.out.println("Enter valid choice....!!!");
  }
  
  }
  }