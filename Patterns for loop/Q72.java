/*
Q68. Write a java program to print this pattern.
	
	A	1	2	3	4
	A	B	1	2	3
	A	B	C	1	2
	A	B	C	D	1
	A	B	C	D	E

*/
import java.util.*;
public class Q72{
  public static void main(String x[]){
  
  int n=5;
  
  for(int i=0;i<n;i++){
   
   for(int j=0;j<=i;j++){
    
	System.out.print((char)('A'+j)+"\t");
	}
	
	for(int j=1;j<=n-i;j++){
    
	System.out.print(j+"\t");
	}
	
	System.out.println();
	
	}
	}
	}
	