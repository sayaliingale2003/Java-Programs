/*
Q82. Write a java program to print this pattern.


             1    
          A	    B   
       2		   3  
    B			      C	 	
4	   5	 6	   7	  8

*/

import java.util.*;
public class Q86{
  public static void main(String x[]){
  
  int num=1;
  for(int i=1;i<=5;i++){
     char ch=65;
	 int flag=1;
    for(int j=1;j<9;j++){
		 
	if(i<=5 && j==6-i || j==4+i ){
	if(i%2==0){
		
		if(i==2){
			System.out.print(ch++ +"\t");
	      
		}else{
			System.out.print(++ch +"\t");
			
		}
	
	}else if(i%2!=0 && flag==1){
	System.out.print(num++ +"\t");

	flag=0;
	}else{
		System.out.print("\t");
		flag=1;
	}
	}else{
		System.out.print("\t");
		//flag=1;
	}
	}
	System.out.println();
	
  }
  }
}