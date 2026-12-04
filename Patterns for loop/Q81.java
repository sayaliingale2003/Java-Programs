/*
Q77. Write a java program to print this pattern.

	A 	B 	C 	D
    A     	    D
    A			D
    A	B	C	D	

*/

import  java.util.*;
public class Q81{
  public static void main(String x[]){
  
  for(int i=1;i<=4;i++){
    char ch=64;
    for(int j=1;j<=4;j++){
	  if(i==1 || j==1 || i==4 || j==4){
	  System.out.print(++ch +"\t");
     }else{
	 System.out.print("\t");
	 ++ch;
	 }
	 }
	 
	 System.out.println();
	 
	 }
	 }
	 }