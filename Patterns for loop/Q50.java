/*
Q46. Write a java program to print this pattern.

					1
				2		2
			3				3
		4						4
	5								5

*/

import java.util.*;
public class Q50{
  public static void main(String x[]){
  
  int n=5;
  
  
    for(int i=1;i<=n;i++){
		
      for(int j=1;j<=n-i;j++){
		  
        System.out.print(" ");
      }
      for(int j=1;j<=i;j++){
		  
        if(j==1){
          System.out.print(i+" ");
        }
      }
      // inner empty spaces
      for(int j=1;j<=(i-1)*2-1;j++){
		  
        System.out.print(" ");
      }
      for(int j=1;j<=i;j++){
		  
        if(j==1 && i!=1){ // right side, skip for first row
          System.out.print(i+" ");
        }
      }
      System.out.println();
    }
  }
}








