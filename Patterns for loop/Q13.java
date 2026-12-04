/*
Q14. Write a java program to print this pattern.

			 *******
			 ******
 			 *****
 			 ****
 			 ***
 			 **
 			 *
 			 **
 			 ***
 			 ****
 			 *****
 			 ******
 			 *******

*/

import java.util.*;
public class Q13{
  public static void main(String x[]){

  int n=7;
  
  for(int i=1;i<=13;i++){
    
	for(int j=1;j<=7;j++){
	
	 if((i<=7 && j<=8-i) || (i>7 && j<=i-6)){
		 System.out.print("*");
	 }
	}
	System.out.println(" ");
	
  }
  }
}