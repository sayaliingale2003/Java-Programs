/*
Q66. Write a java program to print this pattern.

			    A
		    A       B
	    A	    B	    C
    A	    B	    C	     D
A	   B	    C	    D	     E

*/

import java.util.*;
public class Q70{
  public static void main(String x[]){
  
  int n=5;
  
  for(int i=0;i<n;i++){
  
    for(int j=0;j<=n-i-1;j++){
	  System.out.print("\t");
	  }
  
   for(int j=0;j<=i;j++){
   
     System.out.print((char)('A'+j)+"\t\t");
	 
	 }
	 System.out.println();
	 
	 }
	 }
	 }