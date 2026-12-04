/*
Q65. Write a java program to print this pattern.

						A
					B	A
				C	B	A
			D	C	B	A
		E	D	C	B	A

*/

import java.util.*;
public class Q69{
  public static void main(String x[]){
  
  int n=5;
  
  for(int i=0;i<n;i++){
	  
   for(int j=0;j<=n-i-1;j++){
     System.out.print("\t");
	 }
	
   for(int j=i;j>=0;j--){
     System.out.print((char)('A'+j)+"\t");
	 
	 }
	 
	 System.out.println();
	 
	 }
	 }
	 }