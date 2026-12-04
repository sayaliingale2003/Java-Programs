/*
Write a program to prints all characters from capital A to Z along with their ASCII values using a while loop.
Sample Output : 
Character and its ASCII value:
A : 65
B : 66
C : 67
.
.
.
Y: 89
Z: 90
*/

import java.util.*;
public class Q5{
  public static void main(String x[]){
  Scanner sc = new Scanner(System.in);
 
  char ch = 'A';
  
  while(ch>='A' && ch<='Z'){
  
    int ascii = (int) ch;
    System.out.println(ch + " :" + ascii);
	ch++;
	
	}
	}
}