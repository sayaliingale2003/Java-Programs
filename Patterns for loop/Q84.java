/*
Q80. Write a java program to print this pattern.

A      						A
A	B    				B	A
A	B	C  			C	B	A
A	B	C	D	D	C	B	A
A	B	C  			C	B	A
A	B   				B	A
A							A


*/

import java.util.*;
public class Q84{
  public static void main(String x[]){
  
  for(int i=1;i<=7;i++){
    char ch=65;
    for(int j=1;j<=8;j++){
	  if((i<4 && j>=i+1 && j<=8-i) || (i>4 && j>8-i && j<=i))
	  {
	  System.out.print("\t");
	  }else
	  {
		  System.out.print(ch +"\t");
		  if((j<i&&i<=4||j<8-i&&i>4))
		  {
			  ch++;
		  }
		  else if((j>8-i&&i<=4||j>=i+1&&i>4))
		  {
			  ch--;
		  }
	  }
	}
	  System.out.println();
	  
	  }
	  }
	  }