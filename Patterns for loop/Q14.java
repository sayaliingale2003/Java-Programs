/*
Q13. Write a java program to print this pattern.

*	*	*	*	*
*	*	*	*	#
*	*	*	#	#
*	*	#	#	#
*	#	#	#	#

*/

import java.util.*;
public class Q14{
 public static void main(String x[]){
 
 int n=6;
 
 for(int i=n;i>=1;i--){
   
   for(int j=1;j<=i;j++){
   
     System.out.print("* ");
	 
	 }
	 for(int j=n;j>i;j--){
   
     System.out.print("# ");
	 
	 }
	 
	 System.out.println();
	 
	 }
	 }
	 }