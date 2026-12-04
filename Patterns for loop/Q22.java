/*
Q22. Write a java program to print this pattern.

	*	*	*	 *	 *
	  *	           *
		*        *
		  *    *
			 *  

*/
import java.util.*;
public class Q22{
   public static void main(String x[]){
   
   
   for(int i=1;i<=5;i++){
	  for(int j=1;j<=9;j++){
		if(i==1){
			if(j%2==1){
				System.out.print("*");
			}else{
				System.out.print("\t");
			}
		}else{
			if(j==i || j==9-i+1){
			System.out.print("*\t");
		}else{
			System.out.print("\t");
		}
	}
	}
	System.out.println();
}
}
}