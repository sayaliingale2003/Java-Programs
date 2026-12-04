/*
Q31. Write a java program to print this pattern.

					*
				#	#
			*	*	*
		#	#	#	#
	*	*	*	*	*

*/

import java.util.*;
public class Q32{
  public static void main(String x[]){
  
  int n=5;
  
  for(int i=1;i<=n;i++){
  
    for(int j=1;j<=n-i;j++){
		
	 System.out.print(" ");
	 }
	for(int j=1;j<=i;j++){
		
	  if(i%2==0){
		  
	 System.out.print("#");
	 
	 }else{
		 
	 System.out.print("*");
	 
	 }
	 }
	 System.out.println();
	 
	 }
	 }
	 }