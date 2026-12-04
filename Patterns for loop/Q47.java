/*
Q43. Write a java program to print this pattern.

	1	2	3	4	5
	2	2	3	4	5
	3	3	3	4	5
	4	4	4	4	5
	5	5	5	5	5

*/

import java.util.*;
public class Q47{
 public static void main(String x[]){
 
 int n=5;
 
 for(int i=1;i<=n;i++){
  
  for(int j=1;j<=n;j++){
   
   if(j <= i){
          System.out.print(i + " ");
        } else {
          System.out.print(j + " ");
        }
  }
   System.out.println();
   
   }
   }
   }
   
   