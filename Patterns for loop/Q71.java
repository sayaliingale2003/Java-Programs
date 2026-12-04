/*
Q67. Write a java program to print this pattern.

	A	B	C	D	E
	  A	  B	  C   D
		A	B	C
		  A	  B
			A

*/

import java.util.*;
public class Q71{
   public static void main(String x[]){
   
   int n=5;
   
   for(int i=n;i>0;i--){
    
	for(int j=n;j>i;j--){
	  System.out.print("\t");
	  }
	  
	for(int j=0;j<i;j++){
	  System.out.print((char)('A'+j)+"\t\t");
	  }
	  
	  System.out.println();
	  
	  }
	  }
	  }