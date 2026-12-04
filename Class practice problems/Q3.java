/*
Write a  program that will ask for a person’s name and his/her game score. Then it will ask for a second person’s name and score.
The program will print the winner’s name and also print by how many 
points that person won by comparing the scores. Develop this program by using switch case.

input :
	Enter First player Name : Vaibhav
	Enter First player score : 50
	Enter Second player Name : Rohit
	Enter Second player score : 70
output :
	Rohit won the match by 20 points.
*/

import java.util.*;
public class Q3{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
   System.out.println("enter person1 Name");
   String name1 = sc.next();
   System.out.println("Enter"+" " + name1+" " + "Score");
   int score1 = sc.nextInt();
			
   System.out.println("enter person2 Name");
   String name2 = sc.next();
   System.out.println("Enter"+" " + name2+" " +"Score");
   int score2 = sc.nextInt();
   
   int diff = Math.abs(score1 - score2);
   
   int result = (score1>score2) ? 1:(score2>score1) ? 2: 0;
   
   switch(result){
   
   case 1:
        System.out.println(name1+" " + "is winner");
		System.out.println("Won by "+" "+ diff +"points");
		break;
   case 2:
        System.out.println(name2+" " + "is winner");
		System.out.println("Won by "+" "+ diff +" "+"points");
		break;
	case 0:
        System.out.println("both have equal points");
		break;	
   }
  
           
	}		
  }
  