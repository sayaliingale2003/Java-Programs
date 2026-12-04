//Question 33: There is a JAR full of candies for sale at a mall counter. 
//JAR has the capacity N, that is JAR can contain maximum N candies when JAR is full. 
//At any point of time. JAR can have M number of Candies where M<=N. 
//Candies are served to the customers. JAR never remains empty as when the last k candies are left.
// JAR is refilled with new candies in such a way that JAR gets full.
//Write a code to implement the above scenario. Display JAR at the counter with the available number of candies. 
//Input should be the number of candies one customer can order at a point of time.
// Update the JAR after each purchase and display JAR at Counter.
//Output should give the number of Candies sold and the updated number of Candies in JAR. 
//If Input is more than candies in JAR, return: “INVALID INPUT”.
//Given,
//N=10, where N is NUMBER OF CANDIES AVAILABLE
//K =< 5, where k is the number of minimum candies that must be inside JAR ever.

import java.util.*;
public class Q33{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("number of candies in jar are:");
  int N =sc.nextInt();
  System.out.println("minimum number of candies that must be in jar are:");
  int K=sc.nextInt();
  
  int candies=N;
  System.out.println("candies in the jar="+ candies);
  
  System.out.println("number of candies ordered by customer:");
  int orderedCandies =sc.nextInt();
  
  if(orderedCandies<=0 || orderedCandies>N){
  System.out.println("OOps candies are not available");
  }
  
  //sell candies
  candies = candies - orderedCandies;
  System.out.println("ordered candies="+ orderedCandies);
  System.out.println("remaining candies="+ candies);
  
  if(candies<K){
	  candies=N;
	  System.out.println("Jar refilled");
  }
  
    System.out.println("Candies in JAR after update: " + candies);

 
	}
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
