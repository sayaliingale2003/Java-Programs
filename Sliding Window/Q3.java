/*
Problem 2: Minimum Sum of K Consecutive Elements
Given: Window size K = 2.
Description: Given an integer array, find the minimum sum of any contiguous subarray containing
exactly 2 consecutive elements.
Input Format:
- First line contains integer N.
- Second line contains N space-separated integers.
Output Format: Print the minimum sum of any window of size 2.
Sample Input
6
4 2 1 7 3 2

Sample Output
3

*/
import java.util.*;
public class Q3{
	public static void main(String x[]){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size of array:");
		int n=sc.nextInt();
		
		int arr[]=new int[n];
		System.out.println("Enter values in array:");
		for(int i=0;i<n;i++){
			arr[i]=sc.nextInt();
		}
		
		int k=2;
		int minSum=Integer.MAX_VALUE;
		int wSum=0;
		 for(int i=0;i<k;i++){
			 wSum += arr[i];
		 }
		 if(wSum<minSum){
             minSum = wSum;
		 }
		 
		 for(int i=k;i<arr.length;i++){
			 wSum = wSum - arr[i-k] +arr[i];
			 if(wSum<minSum){
				 minSum=wSum;
			 }
		 }
		   System.out.println("Min sum of window with 3 size is:"+minSum);	

	}
}
		