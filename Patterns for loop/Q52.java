/*
Q48. Write a java program to print this pattern.

	1
	2	*	2
	3	*	3	*	3
	4	*	4	*	4	*	4
	3	*	3	*	3
	2	*	2
	1

*/

import java.util.*;
public class Q52{
  public static void main(String xx[]){
  
  int n=4;
  
  for(int i=1;i<=n;i++){
   
   for(int j=1;j<=2*i-1;j++){
   
   if(j%2==0){
   System.out.print("* ");
   }else{
     System.out.print(i+" ");
	 }
	 }
	 System.out.println();
	 
	 }
	 
  for(int i=n-1;i>=1;i--){
   
   for(int j=1;j<=2*i-1;j++){
   
   if(j%2==0){
   System.out.print("* ");
   }else{
     System.out.print(i+" ");
	 }
	 }
	 System.out.println();
	 
	 }
	 }
	 }