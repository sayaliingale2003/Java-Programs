/*
Q33. Write a java program to print this pattern.

	1	2	3	4	5
	2	3	4	5	6
	3	4	5	6	7
	4	5	6	7	8
	5	6	7	8	9

*/

import java.util.*;
public class Q37{
  public static void main(String x[]){
  
  int n=5;
  
  for(int i=1;i<=n;i++){
    
	for(int j=i;j<=i+n-1;j++){
	  
	 System.out.print(j+ " ");
	
	  }
	  System.out.println();
	  }
	  }
	  }