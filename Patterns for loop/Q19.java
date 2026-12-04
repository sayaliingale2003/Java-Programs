/*
Q19Q. Write a java program to print this pattern.

*	*	*	*	*	*	
  *   *	  *   *   *        
    *	*	*	*
	  *   *   *
	    *   *
		  *

*/

import java.util.*;
public class Q19{
   public static void main(String x[]){
   
   int n=6;

for(int i=1;i<=n;i++){
	for(int j=1;j<=n;j++){
		if(j>=i){
			System.out.print("*\t\t");
		}else{
			System.out.print("\t");
		}
	}
	System.out.println();
	
}
}
}