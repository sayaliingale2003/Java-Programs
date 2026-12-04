/*
Q25. Write a java program to print this pattern.

				*
			*	*	*
		*		*		*
	*			*			*
*	*	*	*	*	*	*	*	*
	*			*			*
		*		*		*
			*	*	*
				*
*/

import java.util.*;
public class Q25{
  public static void main(String x[]){
    int n = 5;
    
    // upper + middle
    for(int i=1;i<=n;i++){
      for(int j=1;j<=2*n-1;j++){
        if(i==n || j==n || i+j==n+1 || j-i==n-1){
          System.out.print("* ");
        }else{
          System.out.print("  ");
        }
      }
      System.out.println();
    }
    // lower
    for(int i=n-1;i>=1;i--){
      for(int j=1;j<=2*n-1;j++){
        if(j==n || i+j==n+1 || j-i==n-1){
          System.out.print("* ");
        }else{
          System.out.print("  ");
        }
      }
      System.out.println();
    }
  }
}