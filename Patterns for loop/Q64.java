/*
Q60. Write a java program to print this pattern.

	A	A	A	A	A
	B	B	B	B	B
	C	C	C	C	C
	D	D	D	D	D
	E	E	E	E	E


*/

import java.util.*;
public class Q64{
  public static void main(String x[]){
  
  int n=5;
  
  for(int i=0;i<n;i++){
   
   for(int j=0;j<n;j++){
     System.out.print((char)('A'+i)+"\t");
   }
   
   System.out.println();
   
  }
  }
}