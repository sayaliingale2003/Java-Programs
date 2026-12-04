/*
Question 38: Count the number of Perfect numbers in an array.
sum of its divisors equal to the no. itself
*/

import java.util.*;
public class Q38{
	public static void main(String x[]){
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter size of array:");
		int n= sc.nextInt();
		
		int arr[]=new int[n];
		for(int i=0;i<n;i++){
			arr[i]=sc.nextInt();
		}		
		int count=0;
		for(int i=0;i<n;i++){
			int sum=0;
			
			for(int j=1;j<=arr[i]/2;j++){
				if(arr[i]%j==0){
					sum = sum + j;
				}
				   if(arr[i]==sum && arr[i]!=0){
					   count++;
				   }				
			}			
		}
			System.out.println("the perfect nums are:"+count);
		
}
}

