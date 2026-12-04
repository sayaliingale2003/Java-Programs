/*
Q56. Write a java program to print this pattern.

			  	1
            1	    1
        1    	2	    1
     1	    3       3        1
  1 	4	    6	    4	     1

*/

import java.util.*;
public class Q60{
  public static void main(String x[]){
  
  int n=5;
  
  for(int i=1;i<=n;i++){
    
	for(int j=1;j<=n-i;j++){
	  
	  System.out.print(" ");
	
	}
	
	for(int j=1;j<=i;j++){
	  
	  System.out.print(j+" ");
	
	}
	for(int j=1;j<=n-i;j++){
	  
	  System.out.print(" ");
	
	}
  }
  }
  
  }