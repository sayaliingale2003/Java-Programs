/*
Problem 8: First Element of Every Window
Given: Window size K = 4.
Description: Given an integer array, print the first element of every contiguous window of exactly 4
elements.
Input Format:
- First line contains integer N.
- Second line contains N space-separated integers.
Output Format: Print the first element of every window of size 4, separated by spaces.
Sample Input
8
10 20 30 40 50 60 70 80

Sample Output
10 20 30 40 50

*/

import java.util.*;
public class Q9{
	public static void main(String x[]){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size of array:");
		int n=sc.nextInt();
		
		int arr[]=new int[n];
		System.out.println("Enter values in array:");
		for(int i=0;i<n;i++){
			arr[i]=sc.nextInt();
		}
		
		int k=4;
		
		for(int i=0;i<1;i++){
			System.out.println("1st element of window 1 is:"+ arr[0]);
		}
		
		for(int i=k;i<n;i++){
			System.out.println("1st element of window"+(i-k+2)+ "is:"+ arr[i-k+1]);
			
		}
	}
}