/*
Q41. Write a java program to print this pattern.

	1
	3	3	3
	5	5	5	5	5	
	3	3	3
	1
	
*/

import java.util.*;
public class Q45{
  public static void main(String x[]){
  
  int n=5;
  
    // upper part 1,3,5
	
for(int i=1;i<=n;i=i+2){
		
    for(int j=1;j<=i;j++){
		  
        System.out.print(i+" ");
      }
      System.out.println();
    }
    
    // lower part 3,1
	
for(int i=3;i>=1;i=i-2){
		
    for(int j=1;j<=i;j++){
		  
        System.out.print(i+" ");
      }
      System.out.println();
    }
  }
}