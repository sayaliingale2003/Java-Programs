/*
Q45. Write a java program to print this pattern.

	1
	2	3
	4		5
	6			7
	8	9	10	11	12

*/

import java.util.*;
public class Q49{
  public static void main(String x[]){
  
  int n=5;
  int num=1;
  for(int i=1;i<=n;i++){
  
   for(int j=1;j<=i;j++){
	      
      if(i==1 || i==n  || j==1 || j==i){
		  
	System.out.print(num +"\t");
	
	}else{
		
	System.out.print("\t");
	}
	num++;
	}
	System.out.println();
	}
	}
}