/*
Q59. Write a java program to print this pattern.

1        						    1
1	2							2	1
1	2	3					3	2	1
1	2	3	4			4	3	2	1
1	2	3	4	5	5	4	3	2	1

*/

import  java.util.*;
public class Q63{
  public static void main(String x[]){
  
  int n=5;
  
  for(int i=1;i<=n;i++){
  
   for(int j=1;j<=i;j++){
   
    System.out.print(j+"\t");
	
	}
	
   for(int j=1;j<=(n-i)*2;j++){
    System.out.print("\t");
	}
	
   for(int j=i;j>=1;j--){
   
    System.out.print(j+"\t");
	
	}
	
	System.out.println();
	
	}
	}
	}