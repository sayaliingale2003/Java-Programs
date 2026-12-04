//Write a Java program to input electricity units consumed and calculate the total electricity bill
// according to the following rules.

import java.util.*;

public class Q29 {
    public static void main(String x[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your electricity units consumed:");
        int units = sc.nextInt();

        double bill;
        double totalBill;

        if (units <= 50) {
            bill = units * 0.50;
        }
        else if (units <= 100) {
            bill = units * 0.75;
        }
        else if (units <= 150) {
            bill = units * 1.20;
        }
        else {
            bill = units * 1.50;
        }

        totalBill = bill + (bill * 0.20);

        System.out.println("Bill = " + bill);
        System.out.println("Total Bill with 20% surcharge = " + totalBill);

        sc.close();
    }
}
