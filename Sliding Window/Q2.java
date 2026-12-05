/*
Sliding window
Problem 1: Maximum Sum of K Consecutive Elements
Given: Window size K = 3.
Description: Given an integer array, find the maximum sum of any contiguous subarray of exactly 3
elements.
Input Format:
- First line contains integer N.
- Second line contains N space-separated integers.
Output Format: Print the maximum sum of any 3 consecutive elements.
Sample Input
7
2 1 5 1 3 2 6

Sample Output
11

*/
import java.util.*;
public class Q2{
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
		int mSum = Integer.MIN_VALUE;
		for(int i=0;i<k;i++){
			wSum = wSum + arr[i];
		}
		 if(wSum>mSum){
			mSum = wSum;
		}
		 
		 
		for(int i=k;i<arr.length;i++){
			wSum = wSum - arr[i-k] + arr[i];
			if(wSum>mSum){
			mSum = wSum;
		}
		}
			    System.out.println("Max sum of window with 3 size is:"+mSum);	
	}
}