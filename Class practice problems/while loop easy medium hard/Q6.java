/*
Write a C program to prints all characters from capital a to z along with their ASCII values using a while loop.
Sample Output : 
Character and its ASCII value:
a : 97
b : 98
c : 99
.
.
.

y: 121
z: 122


*/

import java.util.*;
public class Q6{
  public static void main(String x[]){
  Scanner sc = new Scanner(System.in);
  
  char ch ='a';
  
  while(ch>='a' && ch<='z'){
     
	 int ascii = (int) ch;
	 System.out.println(ch +":"+ ascii);
	 ch++;
	 
	 
	 }
	 }
	 }