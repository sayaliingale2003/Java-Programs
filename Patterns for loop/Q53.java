/*
Q49. Write a java program to print this pattern.

	1	1	1	1	1	1	1
		2	2	2	2	2	
			3	3	3	
				4
			5	5	5
		6	6	6	6	6
	7	7	7	7	7	7	7


*/

import java.util.*;
public class Q53{
  public static void main(String x[]){
   
  int n=7;
  
  for(int i=1;i<=4;i++){
   
   for (int j=1;j<i;j++){
    System.out.print(" ");
	}
	
  for (int j=1;j<=9-i*2;j++){
    System.out.print(i+" ");
	}
	
   System.out.println();
  }
  
  for(int i=5;i<=7;i++){
   
   for (int j=1;j<=7-i;j++){
    System.out.print(" ");
	}
	
  for (int j=1;j<=i*2-7;j++){
    System.out.print(i+" ");
	}
	
   System.out.println();
  }
  
  }
}