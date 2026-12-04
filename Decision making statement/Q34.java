//Question 34: There are n monkeys sitting on the branches of a tree. Travelers offer bananas and peanuts to the monkeys.

//Each monkey can eat either:
//- k bananas, or
//- j peanuts.

///One monkey comes down at a time, finishes eating, and does not return to the tree. If the remaining bananas are less than k 
//or the remaining peanuts are less than j, one last monkey can still come down and eat the remaining food.

//Write a Java program to input n, k, j, m, and p, and calculate the number of monkeys left on the tree.

//Where:
//n = Total number of monkeys
//k = Number of bananas eaten by one monkey
//j = Number of peanuts eaten by one monkey
//m = Total number of bananas
//p = Total number of peanuts

import java.util.*;
public class Q34{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("Enter total no. of monkeys on tree");
  int n = sc.nextInt();
  System.out.println("Enter total no. of Bananas");
  int m = sc.nextInt();
  System.out.println("Enter total no. of peanuts");
  int p = sc.nextInt();
  System.out.println(" no. of bananas eaten by one monkey");
  int k = sc.nextInt();
  System.out.println("no. of peanuts eaten by one monkey");
  int j = sc.nextInt();
  
  
  int monkeysEatBanana = m/k;
  int monkeysEatPeanuts = p/j;
	  
  int monkeysFed =( monkeysEatBanana + monkeysEatPeanuts);
  System.out.println(" monkeys fed=" + monkeysFed);
  
  if(m%k!=0 || j%p!=0){
	  monkeysFed++;
  }
  int monkeysLeft = n - monkeysFed;
  System.out.println("monkeys left on tree="+ monkeysLeft);
  
  }
  }
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  