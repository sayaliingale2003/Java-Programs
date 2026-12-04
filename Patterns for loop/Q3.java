/*
Q3. Write a java program to print this pattern.

	*	#	*	#	*
	*	#	*	#	*
	*	#	*	#	*
	*	#	*	#	*
	*	#	*	#	*

*/

import java.util.*;
public class Q3{
  public static void main(String x[]){
  Scanner sc = new Scanner(System.in);
  
  System.out.println("Enter n & m");
  int n = sc.nextInt();
  int m = sc.nextInt();
  
  for(int i=1;i<=n;i++){
    
	for(int j=1;j<=m;j++){
	  
	  if(j%2==0){
		  
	    System.out.print("# ");
		
		}else{
			
	    System.out.print("* ");
		}
		
		}
		System.out.println();
		
	
		
		}
		}
		}