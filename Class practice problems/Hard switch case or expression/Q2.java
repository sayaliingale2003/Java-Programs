/*
Que 2:
-------
Write a java program that lets a student select their major (1: Science, 2: Arts, 3: Commerce).
 Then, within each major, the program should prompt the student to select a specific subject. 
 Based on the selected major and subject, the program should print a bill for the course, including
 the tuition fee for that subject.

Majors and Tuition Fees:
	1: Science
	2: Arts
	3: Commerce
1: Science
	1: Physics - $500
	2: Chemistry - $450
	3: Biology - $400
2: Arts
	1: Literature - $300
	2: History - $350
	3: Psychology - $400
3: Commerce
	1: Economics - $350
	2: Accounting - $400
	3: Business Studies - $450
Sample Input 1:
	Select your major:
	1: Science
	2: Arts
	3: Commerce
	1
	Select subject under Science:
	1: Physics
	2: Chemistry
	3: Biology
	2
Sample Output 1:
	You have selected: Science -> Chemistry
	Your course fee is: $450

*/


import java.util.*;
public class Q2{
  public static void main(String x[]){
  Scanner sc = new Scanner(System.in);
  
  System.out.println("Select your major(1.Science, 2.Arts , 3.Commerce)");
  int major = sc.nextInt();
  
  switch(major){
  
  case 1:
  System.out.println("Select subject under Science:(1.Physics, 2.Chemistry, 3.Biology)");
  int subject =sc.nextInt();
  
       switch(subject){
	   
	   case 1:
	   System.out.println("You have selected:");
	   System.out.println("Science -> Physics");
	   System.out.println("Your course fee is: $550");
	   break;
	   
	   case 2:
	   System.out.println("You have selected:");
	   System.out.println("Science -> Chemistry");
	   System.out.println("Your course fee is: $750");
	   break;
	   
	   case 3:
	   System.out.println("You have selected:");
	   System.out.println("Science -> Biology");	
       System.out.println("Your course fee is: $700");	
       break;	   
	   
	   }
	   break;
	   
  case 2:
  System.out.println("Select subject under Arts:(1.Literature, 2.History, 3.Psychology)");
   subject =sc.nextInt();
  
       switch(subject){
	   
	   case 1:
	   System.out.println("You have selected:");
	   System.out.println("Arts ->  Literature");
	   System.out.println("Your course fee is: $350");
	   break;
	   
	   case 2:
	   System.out.println("You have selected:");
	   System.out.println("Arts -> History");
	   System.out.println("Your course fee is: $400");
	   break;
	   
	   case 3:
	   System.out.println("You have selected:");
	   System.out.println("Arts -> Psychology");
	   System.out.println("Your course fee is: $450");
	   break;	 
	   }
	   break;
	   	   
  case 3:
  System.out.println("Select subject under Commerce:(1.Economics, 2.Accounting, 3.Business Studies)");
   subject =sc.nextInt();
  
       switch(subject){
	   
	   case 1:
	   System.out.println("You have selected:");
	   System.out.println("Commerce -> Economics");
	   System.out.println("Your course fee is: $350");
	   break;
	   
	   case 2:
	   System.out.println("You have selected:");
	   System.out.println("Commerce ->  Accounting");
	   System.out.println("Your course fee is: $800");
	   break;
	   
	   case 3:
	   System.out.println("You have selected:");
	   System.out.println("Commerce ->  Business Studies");
	   System.out.println("Your course fee is: $250");
	   break;	   
	   
	   }
 
    }
  }
}