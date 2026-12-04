//Question 25 : Write a java program to find the total number of notes in a given amount.

import java.util.*;

public class Q25 {
    public static void main(String x[]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter amount:");
        int amount = sc.nextInt();

        if (amount >= 500) {
            int notes = amount / 500;
            amount = amount - (notes * 500);
            System.out.println("Notes of 500 = " + notes);
        }

        if (amount >= 200) {
            int notes = amount / 200;
            amount = amount - (notes * 200);
            System.out.println("Notes of 200 = " + notes);
        }

        if (amount >= 100) {
            int notes = amount / 100;
            amount = amount - (notes * 100);
            System.out.println("Notes of 100 = " + notes);
        }

        if (amount >= 50) {
            int notes = amount / 50;
            amount = amount - (notes * 50);
            System.out.println("Notes of 50 = " + notes);
        }

        if (amount >= 20) {
            int notes = amount / 20;
            amount = amount - (notes * 20);
            System.out.println("Notes of 20 = " + notes);
        }

        if (amount >= 10) {
            int notes = amount / 10;
            amount = amount - (notes * 10);
            System.out.println("Notes of 10 = " + notes);
        }

        if (amount >= 5) {
            int notes = amount / 5;
            amount = amount - (notes * 5);
            System.out.println("Notes of 5 = " + notes);
        }

        if (amount >= 1) {
            int notes = amount / 1;
            amount = amount - (notes * 1);
            System.out.println("Notes of 1 = " + notes);
        }

        if (amount == 0) {
            System.out.println("Amount distributed successfully.");
        }
    }
}


  
  
  
  
  
  
  
  
  
  
 
