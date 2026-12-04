/*
Q23. Write a java program to print this pattern.

			*
	     *     *
      * 	*     *
    *    *     *    *
  *   *     *	  *    *

*/

import java.util.*;
public class Q23{
  public static void main(String x[]){
    

for(int i=1;i<=5;i++){
	for(int j=1;j<=9;j++){
     if(j>=6-i && j<=4+i){	
	   if( i==5 || j==6-i || j==4+i){
		System.out.print("*\t");
	}else{
		System.out.print("\t");
	}
	}else{
		System.out.print("\t");
	}
	}
	System.out.println();
}
  }
}



