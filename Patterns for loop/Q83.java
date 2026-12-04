/*
Q79. Write a java program to print this pattern.

A
B	C
C		D
D			E
E	F	G	H	I


*/

import java.util.*;
public class Q83{
	 public static void main(String x[]){
		    
		 for(int i=1;i<=5;i++){
			 
			 for(int j=1;j<=5;j++){
				 
				 if(i==5 || j==1 || i==j){
					 char ch;
                       if(i==5){
                            ch=(char)(64+i+j-1); // E F G H I
                      }else if(j==1){
                             ch=(char)(64+i); // B,C,D
                      }else{
                           ch=(char)(64+i+1); // C,D,E
                     }
                          System.out.print(ch+"\t");
                     }else{
                        System.out.print("\t");
                    }
			 }
			 System.out.println();
			 
		 }
	 }
}
