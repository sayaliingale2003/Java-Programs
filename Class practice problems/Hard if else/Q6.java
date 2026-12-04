/*
Que :6
You are developing a ticket pricing system for a theme park. Write a program that takes the following inputs from a customer:

Age (integer)
Height in centimeters (float)
Whether the customer has a VIP pass (y or n)

The program should calculate the ticket price based on the following rules:
Children under 3 years old (inclusive) get in for free.
Children aged 4 to 12 (inclusive) pay Rs.20.
Adults aged 13 to 64 (inclusive) pay Rs.100.
Seniors aged 65 and above pay Rs.50.

However, there are some additional considerations based on height:
If the customer is above 180 cm in height, they pay an extra 50.
If the customer is between 120 cm (inclusive) and 180 cm (inclusive), no additional charge applies.
If the customer is below 120 cm, they receive a 50% discount on the base ticket price.
If the customer has a VIP pass, they get a 10% discount on the final ticket price.

Write a program that implements these pricing rules and provides the following output:
The customer's age, height, and VIP pass status.
The calculated base ticket price before any discounts or additional charges.
Any discounts or additional charges applied based on height.
The final ticket price after applying all discounts and charges.
Additionally, if the customer's age is below 0 or height is negative, the program should provide an error message.

*/  
  
  
import java.util.*;
public class Q6{
  public static void main(String x[]){
  Scanner sc = new Scanner(System.in);
  
  System.out.println("Enter your age");
  int age = sc.nextInt();
  System.out.println("Enter your height in cm");
  float height = sc.nextFloat();
  System.out.println("Do you have VIP Pass (Y/N)");
  char pass = sc.next().charAt(0);
  
  int baseTicketPrice = 0;
  int finalTicketPrice = 0;
  int discount = 0;
  
  // 1. Age base price
  if(age >= 0 && age <= 3){
     System.out.println("You can get in for free");
     baseTicketPrice = 0;
  } else if(age >= 4 && age <= 12){
     baseTicketPrice = 20;
  } else if(age >= 13 && age <= 64){
     baseTicketPrice = 100;
  } else if(age >= 65){
     baseTicketPrice = 50;
  } else{
     System.out.println("You entered wrong age");
     return; // stop program
  }
  System.out.println("baseTicketPrice = " + baseTicketPrice);

  if(baseTicketPrice == 0){
      finalTicketPrice = 0;
  } else {
      // 2. Height charges
      if(height > 180){
          System.out.println("You have to pay extra Rs.50");
          finalTicketPrice = baseTicketPrice + 50;
      } else if(height >= 120 && height <= 180){
          System.out.println("No applied charges");
          finalTicketPrice = baseTicketPrice;
      } else if(height > 0 && height < 120){
          System.out.println("You will receive 50% discount on base ticket price");
          discount = baseTicketPrice * 50 / 100;
          finalTicketPrice = baseTicketPrice - discount;
      } else{
          System.out.println("You entered wrong height");
          return;
      }

      // 3. VIP Pass check - should be separate
      if(pass == 'Y' || pass == 'y'){
          System.out.println("You will receive 10% discount on final ticket price");
          int vipDiscount = finalTicketPrice * 10 / 100;
          finalTicketPrice = finalTicketPrice - vipDiscount;
      } else {
          System.out.println("No VIP Pass");
      }
  }
  
  System.out.println("Final Ticket Price is = " + finalTicketPrice);
 
  }
}