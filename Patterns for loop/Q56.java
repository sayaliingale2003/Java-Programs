/*
Q52. Write a java program to print this pattern.

	1	0	0	0	1
	0	1	0	1	0
	0	0	1	0	0
	0	1	0	1	0
	1	0	0	0	1

*/

import java.util.*;
public class Q56{
  public static void main(String x[]){
  
  int n=5;
  
  for(int i=1;i<=n;i++){
   
   for(int j=1;j<=n;j++){
       if( j==n-i+1 || i==j ){
	   
	     System.out.print("1 ");
	 }else{
	    System.out.print("0 ");
	 }
	 
	 }
	 System.out.println();
	 
	 }
	 }
	 }