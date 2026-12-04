/*
Q54. Write a java program to print this pattern.
		     1
   	     2       2
     3   		     3
  4     		        4
5	 5	     5	     5	   5	

*/
   
import java.util.*;
public class Q58{
 public static void main(String x[]){
   int n=5;
   for (int i=1;i<=n;i++){
     for(int j=1;j<=n-i;j++){
       System.out.print("\t");
     }
     for(int j=1;j<=2*i-1;j++){
       if(j==1 || j==2*i-1 || i==n || i==1){
         System.out.print(i+"\t");
       }else{
         System.out.print("\t");
       }
     }
     System.out.println();
   }
 }
}