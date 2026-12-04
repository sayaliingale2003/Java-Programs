/*
Q58. Write a java program to print this pattern.

1       					      9
    2     			         8
  		3				7
   			4		6
                5
   			4 		6
  		3   		     7
    2     				     8
1       						 9

*/

import java.util.*;
public class Q62{
  public static void main(String x[]){
  
  int n=5;
  
  for(int i=1;i<=n;i++){
   
   for(int j=1;j<=9;j++){
    if(i==j){
	System.out.print(i+"\t");
	
	}else if(j==10-i){
		
		if(i!=5){
		System.out.print(j+"\t");
	}
	}else{
	System.out.print("\t");
	}
   }
   
	System.out.println();
	
   }
   
  
    for(int i=n-1;i>=1;i--){
		
      for(int j=1;j<i;j++)
		  
		System.out.print("\t");
      
        System.out.print(i+"\t");
      
      if(i!=n){
		  
        for(int j=1;j<=(n-i)*2;j++) 
			
	      System.out.print("\t");
          System.out.print((10-i)+"\t");
      }
      System.out.println();
    }
  }
}
	
	