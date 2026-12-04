/*
Q30. Write a java program to print this pattern.

	*	*	*	*	*	*	*
	*	*				*	*
	*		*		*		*
	*			*			*
	*		*		*		*
	*	*				*	*
	*	*	*	*	*	*	*

*/

import java.util.*;
public class Q31{
  public static void main(String x[]){
    
  int n=7;
  
  for(int i=1;i<=n;i++){
  
    for(int j=1;j<=n;j++){
	 
	 if(i==1 || j==1 || i==n || j==n || i==j || i+j==8){
	 
	    System.out.print("*");
		
	}else{
		System.out.print(" ");
}
}
System.out.println();

}
}
}