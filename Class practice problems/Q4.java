/*Write a program to accept id from user and display department.

 11 to 15 is Software department

  16 to 20 is Developer department

  21 to 23 is Management department

input :
	Enter id : 12
output :
	Software department
*/

import java.util.*;
public class Q4{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("Enter your ID");
  int id = sc.nextInt();
    
  switch(id){
  
  case 11:case 12:case 13: case 14: case 15:
         System.out.println("Your department is software department");
		 break;
  case 16: case 17: case 18 : case 119: case 20:
         System.out.println("Your department is developer department");
		 break;
  case 21: case 22:case 23 : case 24 : case 25:
         System.out.println("Your department is management department");
		 break;
  default:
         System.out.println("INVALID INPUT");

  }
  }
  }