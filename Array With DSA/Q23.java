/*
Question 23: Write a Java program to find the Majority Element of an array.
A majority element in an array of size n is an element that appears more than n/2 times.
There can be at most one majority element in the array.
*/

import java.util.*;
public class Q23{
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter size of array:");
		int n=sc.nextInt();
		
		int arr[] = new int[n];
		for(int i=0;i<n;i++){
			arr[i]=sc.nextInt();
		}
		
		for(int i=0;i<n;i++){
			int count=0;
			for(int j=0;j<i;j++){
					if(arr[i]==arr[j]){
					count++;
				}
			}
				if(count>=n/2){
                     System.out.println("Majority element is "+arr[i]+" count is "+count);
				     return;				
		}	
			}
		System.out.println("No majority element");
		
	}
}
   