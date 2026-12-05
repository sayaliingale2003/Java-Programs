/*
Problem 4: Count Windows Whose Sum Is Greater Than Target
Given: Window size K = 3, target sum X = 10.
Description: Given an integer array, count how many contiguous windows of exactly 3 elements
have a sum strictly greater than 10.
Input Format:
- First line contains integer N.
- Second line contains N space-separated integers.
Output Format: Print the total number of windows whose sum is greater than 10.
Sample Input
6
1 2 3 4 5 6

Sample Output
2

*/

import java.util.*;
public class Q5{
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
		int TargetSum=10;
		int wSum=0;
		
		int count=0;
		for(int i=0;i<k;i++){
			wSum += arr[i];
		}
		if(wSum>TargetSum){
			TargetSum = wSum;
			count++;
		}
		
		for(int i=k;i<arr.length;i++){
			wSum = wSum - arr[i-k] +arr[i];
			if(wSum>TargetSum){
				TargetSum = wSum;
				count++;
			}
		}
		System.out.println("Count is:"+count);
	}
}