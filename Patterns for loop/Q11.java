/*
Q11. Write a java program to print this pattern.

*
*	*
* 		*
*  			*
*	*	*	*	*

*/

import java.util.*;
public class Q11{
  public static void main(String x[]){
  
  
  int n=6;
  
  for(int i=1;i<=n;i++){
  
    for(int j=1;j<=i;j++){
	
	  if(i==j || i==n || j==1){
	    System.out.print("*");
		
		}else{
	    System.out.print(" ");
		
		}
		
		}
		System.out.println();
		}
		}
}