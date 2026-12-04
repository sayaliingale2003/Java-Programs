/*Develop below program using switch case)
         
        Write a program that will read and a character from console. The
         character could be d for deposit or w for withdrawal.
          Starting with a Minimum balance of 2000.
          Ask the user to initialize the minimum balance and don't allow 0 and -ve
          values if it is 0 or -ve then print "Ammount Can't be stored".
          If the user want deposit operation then ask how much ammount he want to
         deposit and add that ammount
         with balance and print the balance.
        if the user want withdrwal operation then ask how much ammount he want to
         withdrwal and substract that
         ammount from the balance and print the balance.
         
          [Note: If the deposit ammount is negetive or 0 print "Invalid ammount".
          
          If the withdrawl ammount is negetive , 0 or greater than balance then print
          "Invalid ammount"]
		  */
		  
import java.util.*;
public class Q10{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("Enter your choice(d,w)");
  char ch = sc.next().charAt(0);
  int amount=0;
  
  int balance=1000 ; 
 
  switch(ch){
  
  case 'd':
       System.out.println("How much Amount you want to deposit");
	   amount=sc.nextInt();
       if(amount<=0){
       System.out.println("Invalid Amount");
	   }else{
	   balance += amount;
	   System.out.println("TotalBalance ="+ balance);

	   break;
  }
  case 'w':
       System.out.println("How much Amount you want to withdraw");
	    amount=sc.nextInt();
       if(amount<=0){
       System.out.println("Invalid Amount");
	   break;
	   }else{
	   balance -=amount;  
	   System.out.println("TotalBalance ="+ balance);
	   //-= or += are compound assignment operator 
	   break;
  }
  default:
      System.out.println("Enter valid amount");
  }
  }
  }