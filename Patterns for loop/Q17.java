/*
Q16. Write a java program to print this pattern.

	*	*	*	*	*
	*			*
	*		*
	*	*
	*

*/

import java.util.*;
public class Q17{
  public static void main(String x[]){
   
   
  int n= 5;
  
  for(int i=n;i>=1;i--){
  
    for(int j=1;j<=i;j++){
	  
	  if(i==n || i==j  || j==1){
	    System.out.print("*");
		
		}else{
	    System.out.print(" ");
		
		}
		}
		System.out.println();
		
		}
		}
		}