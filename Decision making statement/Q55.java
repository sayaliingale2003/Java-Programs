//Question 55: Develop a Java program using switch to print the day type for an input day number (1-7):
//? 1 for Monday, …, 7 for Sunday.
//? For 1-5, display “Weekday”; for 6-7, display “Weekend”.

import java.util.*;
public class Q55{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("Enter day (1:Monday, 2:Tuesday , 3:Wednesday, 4:Thursday, 5:Friday, 6:Saturday, 7:Sunday)");
  int day = sc.nextInt();
  
  
  switch(day){
    case 1:
	System.out.println("Weekday");
	break;
	case 2:
	System.out.println("Weekday");
	break;
	case 3:
	System.out.println("Weekday");
	break;
	case 4:
	System.out.println("Weekday");
	break;
	case 5:
	System.out.println("Weekday");
	break;
	case 6:
	System.out.println("Weekend");
	break;
	case 7:
	System.out.println("Weekend");
	break;
	default:
	System.out.println("INVALID INPUT");
  }
  
  
  }
}