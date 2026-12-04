/*

Q10. Write a java program to print this pattern.
		
*  *  *  *  *  *  *  *  *
   *  *  *  *  *  *  *
	  *  *  *  *  *
	     *  *  *
			*

*/

import java.util.*;
public class Q10{
  public static void main(String x[]){
  
  
  for(int i=1;i<=5;i++){
     
	 for(int j=1;j<=10-i;j++){
	   
	   if(j>=i && j<=10-i){
		   System.out.print("*");
	   }else{
		   System.out.print(" ");
		   
	   }
	 }	
		
		System.out.println(" ");
		
		}
		}
		}