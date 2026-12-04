/*
Q26. Write a java program to print this pattern.

	*	*	*	*	*	*	*	*	*
	*	*	*	*		*	*	*	*
	*	*	*				*	*	*
	*	*						*	*
	*								*
	*	*						*	*
	*	*	*				*	*	*
	*	*	*	*		*	*	*	*
	*	*	*	*	*	*	*	*	*

*/

import java.util.*;
public class Q26{
  public static void main(String x[]){
   
	 
int n = 5; // size
// upper part -> i = 1 to 5
for(int i=1; i<=n; i++){
  for(int j=1; j<=9; j++){
    if(j <= 6-i || j >= 4+i) 
	System.out.print("* ");
    else System.out.print("  ");
  }
  System.out.println();
}
// lower part -> i = 1 to 4
for(int i=1; i<=n-1; i++){
  for(int j=1; j<=9; j++){
    if(j <= i+1 || j >= 9-i) 
	System.out.print("* ");
    else System.out.print("  ");
  }
  System.out.println();
}

  }
}