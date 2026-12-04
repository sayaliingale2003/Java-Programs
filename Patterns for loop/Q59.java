/*
Q55. Write a java program to print this pattern.

					1
                1	2	1   	
            1 	2	3	2	1
        1	2	3	4	3	2	1
 			1	2	3	2	1	
                1	2	1	
                    1

*/

import java.util.*;
public class Q59{
  public static void main(String x[]){
   
   
   int n=4;
   
   for(int i=1;i<=n;i++){
    
	for(int j=1;j<=n-i;j++){
	
	 System.out.print("\t");
	 }
	 
	for(int j=1;j<=i;j++){
	
	 System.out.print(j+"\t");
	 
	 }
	 
	 for(int j=i-1;j>=1;j--){
	
	 System.out.print(j+"\t");
	 }
	 System.out.println();
	 }
	 
   for(int i=n-1;i>=1;i--){
    
	for(int j=1;j<=n-i;j++){
	
	 System.out.print("\t");
	 }
	 
	for(int j=1;j<=i;j++){
	
	 System.out.print(j+"\t");
	 
	 }
	 
	 for(int j=i-1;j>=1;j--){
	
	 System.out.print(j+"\t");
	 }
	 System.out.println();
	 }
	 }
	 }