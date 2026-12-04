/*
Q57. Write a java program to print this pattern.

	    		1
   		    1       1
    	1   		    1
 	1     		            1
1	    2	    3	   4	    1

*/

import java.util.*;
public class Q61{
  public static void main(String x[]){
  
  int n=5;
  
  for(int i=1;i<=n;i++){
    
	for(int j=1;j<=n-i;i++){
	  
	  System.out.print(" ");
	  }
	  
	for(int j=1;j<=i;i++){
	  
	  System.out.print(" ");
	  }
	  