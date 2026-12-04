/*
Que :5
-------
Write a java program to calculate the total bill for a customer based on the type of tea and the number of cups ordered.

1. The program should display a menu to the customer with the available tea options and their prices.
2. The program should ask the customer to enter their choice of tea from the menu.
3. The program should ask the customer to enter the number of cups they want to order.
4. Based on the type of tea and the number of cups ordered, the program should calculate the total bill.
5. The program should display the total bill to the customer.

case 1 :
input :
	Tea Menu:
	1. Masala Tea - Rs. 10 per cup
	2. Ginger Tea - Rs. 15 per cup
	3. Lemon Tea - Rs. 20 per cup
	Enter your choice (1/2/3): 2
	Enter the number of cups: 3
output :
	Total bill: Rs. 45.00
case 2 :
input :
	Tea Menu:
	1. Masala Tea - Rs. 10 per cup
	2. Ginger Tea - Rs. 15 per cup
	3. Lemon Tea - Rs. 20 per cup
	Enter your choice (1/2/3): 3

	Enter the number of cups: 2
output :
	Total bill: Rs. 40.00
case 3 :
input :
	Tea Menu:
	1. Masala Tea - Rs. 10 per cup
	2. Ginger Tea - Rs. 15 per cup
	3. Lemon Tea - Rs. 20 per cup
	Enter your choice (1/2/3): 4

	Enter the number of cups: 2
output :
	Invalid Choice please enter valid option.
*/



import java.util.*;
public class Q5{
  public static void main(String x[]){
  Scanner sc = new Scanner(System.in);
  
  
  System.out.println("Tea Menu");
  System.out.println("1.Masala Tea - Rs. 10 per cup");
  System.out.println("2.Ginger Tea - Rs. 15 per cup");
  System.out.println("3.Lemon Tea - Rs. 20 per cup");
  System.out.println("Enter your choice");
  int choice = sc.nextInt();
  int cups;
  
	if(choice ==1)  {
            System.out.println("Enter the number of cups");
            cups = sc.nextInt();
            System.out.println("The number of cups = "+ cups);
            int bill = cups * 10;
			System.out.println("Your Total Bill is="+ bill);
	}
	else if(choice ==2)  {
            System.out.println("Enter the number of cups");
            cups = sc.nextInt();
            System.out.println("The number of cups = "+ cups);
            int bill = cups * 15;
			System.out.println("Your Total Bill is="+ bill);
	}
	else if(choice ==3)  {
            System.out.println("Enter the number of cups");
            cups = sc.nextInt();
            System.out.println("The number of cups = "+ cups);
            int bill = cups * 20;
			System.out.println("Your Total Bill is="+ bill);
	}else {
		System.out.println("You entered wrong choice");
	}
  
  }
  }