/*
Q26. Write a java program to print this pattern.

	*						*
	*	*				*
	*	*	*		*
	*	*	*	*
	*	*	*	*	*
	*	*	*	*	*	*
	*	*	*	*	*	*	*

*/

import java.util.*;
public class Q27{
  public static void main(String x[]){
   
  for(int i=1;i<=7;i++){
     for(int j=1;j<=7;j++){
		 if(j<=i || j==7-i+1 ){
	   System.out.print("*\t");
	   
	   }else{
		   System.out.print("\t");
	   }	  
	 }
	   System.out.println();
	   
	   }
	   }
	   }