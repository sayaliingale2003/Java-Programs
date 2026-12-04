/*
Q84. Write a java program to print this pattern.


	D
	D	C
	D	C	B
	D	C	B	A
	D	C	B
	D	C
	D

*/

import java.util.*;
public class Q88{
  public static void main(String x[]){
  
  for(int i=1;i<=7;i++)
  {
    char ch=68;
    for(int j=1;j<=4;j++)
	{
	
	   if(j<=i && i<=4 || i>4 && j<=8-i)
	   {
	     System.out.print(ch-- +"\t");
	   }

	}
	
	System.out.println();
	}
	}
	}