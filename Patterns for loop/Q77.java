/*
Q73. Write a java program to print this pattern.
		
	A	B	C	D	E
		1	2	3	4
			A	B	C
				1	2
					A



import java.util.*;
public class Q77{
  public static void main(String x[]){
  
  int n=5;
  int num=1;
  char ch='A';
  
  for(int i=1;i<=n;i++){
  
   for(int j=1;j<=n;j++){
    if(j>=i){
		if(i%2==0){
	 System.out.print(num++ +"\t");
	 }else {
	 System.out.print(ch++ +"\t");
	 }
	 }else{
		 System.out.print("\t");
	 }
	 }
	 
	 System.out.println();
	 }
	 }
	 }
	 */
	 /*
	   A	B	C	D	E
		    1	2	3	4
			    A	B	C
				    1	2
					    A
	*/
	
	
	import java.util.*;
	public class Q77{
		public static void main(String x[]){
			
		for(int i=1;i<=5;i++){
			char ch=65;
			int num=1;
			
			for(int j=1;j<=5;j++){
				
				if(j>=i ) {
					if(i%2==1){
					System.out.print(ch++ +"\t");
					
				}else{
					System.out.print(num++ +"\t");
				}
				}else{
					
					System.out.print("\t");
					
				}
			}
			
			System.out.println();
		}
		}
	}