/*
Q69. Write a java program to print this pattern.

	1
	A	B
	1	2	3
	A	B	C	D
	1	2	3	4	5


*/

import java.util.*;
public class Q73{
 public static void main(String x[]){
 
 int n=5;
 
 for(int i=0;i<n;i++){	 
	
		 if(i%2==0){
			  for(int j=1;j<=i+1;j++){
		      System.out.print(j+"\t");
			
			  }
		 }else{
			for(int j=0;j<=i;j++){
            System.out.print((char)('A'+j)+"\t");		 
	 }
		 }
	 System.out.println();
	 
 }
 }
}