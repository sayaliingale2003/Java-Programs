/*
Q70. Write a java program to print this pattern.

	1	A	2	B	3
	C	4	D	5	E
	6	F	7	G	8
	H	9	I	10	J
	11	K	12	L	13

*/

 

import java.util.*;
public class Q741{
  public static void main(String x[]){
  
  int n=5;
  int num=0;
  int letter=0;
 
  
  for(int i=1;i<=n;i++){
    for(int j=1;j<=n;j++){
	 if(i==j || j==6-i || i==3 ||(i+j)%2==0){
	 num++;
	 System.out.print(num+"\t");
	 }else{
		 System.out.print((char)('A'+letter++) +"\t");
		
	}
	}
	 System.out.println();
	 
	 }
	 }
	 }