/*
Que 1 :
--------
Write a java program that asks the user to select a category (1: Fruits, 2: Vegetables) and 
then within each category, provides further options. The program should display the selected 
item based on the user's input using a nested switch statement.

Category Options:

1: Fruits
2: Vegetables
Under Fruits (Option 1):
1: Apple
2: Banana
Under Vegetables (Option 2):
1: Carrot
2: Potato
-> The program should first prompt the user to select a category.
-> Based on the category selected, it should ask the user to choose an item within that category.
-> The program should display the name of the selected item.

Sample Input 1:
	Select a category:
	1: Fruits
	2: Vegetables
	1
	Select fruit:
	1: Apple
	2: Banana
	2
Sample Output 1:
	Banana

*/

import java.util.*;
public class Q1{
  public static void main(String x[]){
  Scanner sc = new Scanner(System.in);
  
  System.out.println("Select a Category(1.Fruits , 2.Vegetables)");
  int category = sc.nextInt();
  
  switch(category){

  case 1:
  System.out.println("Select Fruit(1.Apple , 2.Banana)");
  int fruit = sc.nextInt();
      switch(fruit){
		 case 1:
            System.out.println("Apple");
			break;
		 case 2:
            System.out.println("Banana");
            break;
		 default:
		    System.out.println("Invalid fruit choice");
	 }
	 break;
	 
  case 2:
  System.out.println("Select Vegetable(1.Carrot , 2.Potato)");
  int vegetable = sc.nextInt();
      switch(vegetable){
		 case 1:
            System.out.println("Carrot");
			break;
		 case 2:
            System.out.println("Potato");
            break;
		 default:
		    System.out.println("Invalid vegetable choice");
	 }
  }
  
  }
  }