/*
Question 37: Count the number of prime numbers in an array.
*/

import java.util.*;
public class Q37{
	public static void main(String x[]){
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter size of array:");
		int n=sc.nextInt();
		
		int arr[]=new int[n];
		for(int i=0;i<n;i++){
			arr[i]=sc.nextInt();
		}
		
		int count=0;
		for(int i=0;i<n;i++){
		  int num=arr[i];
		  boolean isPrime=true;
		  
		  if(num<=1){
			  isPrime=false;
			  
		  }else{
			 for(int j=2;j<num;j++){   //j from 2 as 0 & 1 can never  be prime
				 if(num%j==0){
					 isPrime=false;
					 break;
				 }
			 }
		  }
		  if(isPrime){
			count++;
		}
				
	}
		System.out.println("count of prime nums is: " + count);		
	}
}




