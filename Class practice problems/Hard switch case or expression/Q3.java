/*
Que 3 :
--------
Write a java program to take user Id as 1001 and Pasword as 1010. Ask the user to enter his id, if the id is valid 
then ask the user to enter his password ,if the password is correct then print the name of the user, otherwise 
the program will print incorrect Passoword and if the Id doesnot exits, the program will print Incorrect Id.
develop this program by using Switch case.
*/


import java.util.*;
public class Q3{
   public static void main(String x[]){
   Scanner sc = new Scanner(System.in);
   
   final int id = 1001;
   final int pass = 1010;
   
   System.out.println("Enter your ID");
   int userId = sc.nextInt();
   
   switch(userId){
   
   case id:
          System.out.println("Enter your password");
		  int userPass = sc.nextInt();
		  
          switch(userPass){
			  
          case pass :
		  System.out.println("Welcome");
		  
		  System.out.println("Enter your name");
		  String name = sc.next();
		  System.out.println("The user name is :"+ name);
		  break;
		  
		  default:
		  System.out.println("Incorrect Password");
		  break;
   
   }
   break;
    
   default:
    System.out.println("Incorrect User ID");
	break;
   }
   
   
   }
}