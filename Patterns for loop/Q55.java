/*
Q51. Write a java program to print this pattern.

	1	2	3	4	#
	1	2	3	#	5
	1	2	#	4	5
	1	#	3	4	5
	#	2	3	4	5


*/

import java.util.*;
public class Q55{
  public static void main(String x[]){
  
  int n=5;
  
  for(int i=1;i<=n;i++){
    
	for(int j=1;j<=n;j++){
	if(j==n-i+1){
	  
	  System.out.print("# ");
	  }else{
	 
	 System.out.print(j+" ");
	 }
	 }
	 System.out.println();
	 
	 }
	 
	 }
	 }