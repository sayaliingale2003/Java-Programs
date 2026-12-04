/*
Q15. Write a java program to print this pattern.

		#	#	#	#	#
		#	#
		#		#
		#			#
		#				#

*/

import java.util.*;
public class Q16{
  public static void main(String x[]){
  
  int n=5;
   
  for(int i=1;i<=n;i++){
    
	for(int j=1;j<=n;j++){
	
	  if(j==1 || i==1 || i==j){
	    System.out.print("# ");
		}else{
	    System.out.print(" ");
		}
		
		}
		System.out.println();
		
		}
		}
		}