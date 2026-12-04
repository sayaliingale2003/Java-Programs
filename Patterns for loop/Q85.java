/*
Q81. Write a java program to print this pattern.

A	B	C	D	E	D	C	B	A
A								A
A								A
A								A
A								A

*/

import java.util.*;
public class Q85{
 public static void main(String x[]){
 
 for(int i=1;i<=5;i++){
 char ch=65;
   for(int j=1;j<=9;j++){
   
   if(j==1 || j==9 || i==1){
   System.out.print(ch +"\t");
   if(i==1&&j<5)
   {
	   ch++;
   }
   else if(i==1&&j>=5)
   {
	   ch--;
   }
   
   }else{
	   System.out.print("\t");
   }
   }
   
   System.out.println();
   
   }
   }
   }