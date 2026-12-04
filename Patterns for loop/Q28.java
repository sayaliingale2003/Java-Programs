/*
Q28. Write a java program to print this pattern.

	*   *   *
	*	*
	*		
	*
	*	*
	*	*	*
*/

import java.util.*;
public class Q28{
  public static void main(String x[]){
   
  int n = 3;
  
  for(int i=n;i>=1;i--){
    
	for(int j=1;j<=i;j++){
	  
	  System.out.print("* ");
	  }
	  System.out.println();
	  }
	  
  for(int i=1;i<=n;i++){
    
	for(int j=1;j<=i;j++){
	  
	  System.out.print("* ");
	  }
	  System.out.println();
	  }
	  
  }
}
