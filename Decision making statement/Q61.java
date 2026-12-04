//Question 61: Create a Java program to simulate a basic food ordering system using switch:
//1: Burger
//2: Pizza
//3: Pasta
//4: Sandwich
//Display the price for the selected item. 

import java.util.*;
public class Q61{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("select an item");
  int item = sc.nextInt();
  
  switch(item){
  
  case 1:
        System.out.println("Burger");
		System.out.println("Burger=Rs.100");
		break;
  case 2:
        System.out.println("Pizza=Rs.65");
		break;
  case 3:
        System.out.println("Pasta=Rs.59");
		break;
  case 4:
        System.out.println("Sandwich=Rs.140");
		break;
		
  }
  }
  }
  
  /*
  import java.util.Scanner;

public class FoodOrderingSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your choice (1: Burger, 2: Pizza, 3: Pasta, 4: Sandwich):");
        int choice = scanner.nextInt();

        switch (choice) {
            case 1:
                System.out.println("Burger - ?120");
                break;
            case 2:
                System.out.println("Pizza - ?150");
                break;
            case 3:
                System.out.println("Pasta - ?100");
                break;
            case 4:
                System.out.println("Sandwich - ?80");
                break;
            default:
                System.out.println("Invalid Selection");
                break;
        }
        scanner.close();
    }
}
  */