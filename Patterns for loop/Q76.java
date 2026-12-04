/*
Q72. Write a java program to print this pattern.

A						     I
   B					 H
      C				 G
         D		 F
             E	


*/

import java.util.*;
public class Q76{
  public static void main(String x[]){
   
  int n=5;
  char ch='A';
  char ch1='I';
  
  for(int i=1;i<=n;i++){
  
   for(int j=1;j<=9;j++){
    if(i==j ){
      System.out.print(ch++ +"\t");
	  }else if(j==10-i){
	  System.out.print(ch1-- +"\t");
	  }else{
		  System.out.print("\t");
	  }
   }
	  System.out.println();
	  
	  }
	  }
	  }