//Question 59: Develop a program to simulate a basic banking menu:
//1: Deposit
//2: Withdraw
//3: Check Balance
//4: Exit
//Use a switch to handle user choice and print appropriate messages.

import java.util.*;
public class Q59{
  public static void main(String x[]){
  Scanner sc= new Scanner(System.in);
  
  System.out.println("Enter your choice(1.Deposit, 2.Withdraw, 3.Check Balance , 4.Exit)");
  int choice=sc.nextInt();
  
  System.out.println("Enter total balance");
  int balance = sc.nextInt();
  int amount;

  switch(choice){
  
   case 1: 
         System.out.println("Deposit");
		 System.out.println("Enter amount to deposit");
         amount = sc.nextInt();
		 balance = balance + amount;
		 System.out.println("Updated total balance="+ balance);

   break;
   case 2: 
         System.out.println("Withdraw");
		 System.out.println("Enter amount to Withdraw");
         amount = sc.nextInt();
		 balance = balance - amount;
		 System.out.println("Updated total balance="+ balance);
   break;
   case 3: 
         System.out.println("Check Balance");
		 System.out.println("balanceis="+ balance);

   break;
   case 4: 
         System.out.println("Exit");
   break;
  }
  
  }
  }