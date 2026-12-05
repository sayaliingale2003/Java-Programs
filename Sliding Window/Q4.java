/*
Problem 3: Average of Every K Consecutive Elements
Given: Window size K = 3
Description: Given an integer array, calculate the average of every contiguous subarray of exactly 3
elements. Print the averages in order.

Input Format:
- First line contains integer N.
- Second line contains N space-separated integers.
Output Format: Print all window averages separated by spaces, up to 2 decimal places.
Sample Input
6
2 4 6 8 10 12
Sample Output
4.00 6.00 8.00 10.00


*/

import java.util.*;
public class Q4{
	public static void main(String x[]){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size of array:");
		int n=sc.nextInt();
		
		int arr[]=new int[n];
		System.out.println("Enter values in array:");
		for(int i=0;i<n;i++){
			arr[i]=sc.nextInt();
		}
		
		int k=3;
		
		int wSum=0;
		 for(int i=0;i<k;i++){
			 wSum += arr[i];
			 
		 }
		 float Avg = (float)wSum/3;
		 System.out.println("Average of window 1 with 3 size is:"+Avg );	

		 
		 for(int i=k;i<arr.length;i++){
			 wSum = wSum - arr[i-k] +arr[i];
			  Avg = (float)wSum/3;
		   System.out.println("Average of window"+(i-k+2)+" with 3 size is:"+Avg );	
			 
		 }
		 

	}
}
		