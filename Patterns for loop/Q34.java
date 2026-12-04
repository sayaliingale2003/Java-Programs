/*
Q33. Write a java program to print this pattern.
	*								*
	*	*						*	*
	*	*	*				*	*	*
	*	*	*	*		*	*	*	*
	*	*	*	*	*	*	*	*	*	   
	*	*	*	*		*	*	*	*
	*	*	*				*	*	*
	*	*						*	*
	*								*

*/

import java.util.*;
public class Q34{
  public static void main(String x[]){
  
  int n=9;
  
  //UPPER HALF
  
  for(int i=1;i<=n;i++){
   for(int j=1;j<=i;j++){
	   
     System.out.print("*");
	 
	 }
   for(int j=2;j<=(n-i)*2 ;j++){
	   
     System.out.print(" ");
	 }
   for(int j=1;j<=i;j++){
     System.out.print("*");
	 }
	 
	 System.out.println();
	 
	 }
	 
	 //LOWER HALF
   for(int i=n-1;i>=1;i--){
   for(int j=1;j<=i;j++){
	   
     System.out.print("*");
	 
	 }
   for(int j=2;j<=(n-i)*2 ;j++){
	   
     System.out.print(" ");
	 }
   for(int j=1;j<=i;j++){
     System.out.print("*");
	 }
	 
	 System.out.println();
	 
	 }
	 
	 }
	 }