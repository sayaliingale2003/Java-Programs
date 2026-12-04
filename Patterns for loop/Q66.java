/*
Q62. Write a java program to print this pattern.

	A	B	C	D	E
	B	C	D	E	F
	C	D	E	F	G
	D	E	F	G	H
	E	F	G	H	I

*/

import java.util.*;
public class Q66{
  public static void main(String x[]){
  
  int n=5;
  
  for(int i=0;i<n;i++){
  
  for(int j=0;j<n;j++){
    System.out.print((char)('A'+i+j)+"\t");
	}
	
	System.out.println();
	
	}
	}
	}