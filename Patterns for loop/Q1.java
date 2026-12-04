/*Q1. Write a java program to print this pattern.
	
	*	*	*	*	*
	*	*	*	*	*
	*	*	*	*	*
	*	*	*	*	*
	*	*	*	*	*
	
*/


import java.util.*;
public class Q1{
  public static void main(String x[]){
  Scanner sc = new Scanner(System.in);
  
  System.out.println("Enter n & m");
  int n = sc.nextInt();
  int m = sc.nextInt();
  
  for(int i=1;i<=n;i++){
	  
    for(int j=1;j<=m;j++){
		
	  System.out.print("* ");
	  
	  }
	  
	    System.out.println();
	  }
	  }
}