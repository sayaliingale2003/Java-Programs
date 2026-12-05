/*
Problem 7: Count Odd Numbers in Every Window
Given: Window size K = 3.
Description: Given an integer array, count the number of odd elements in every contiguous window
of exactly 3 elements.
Input Format:
- First line contains integer N.
- Second line contains N space-separated integers.
Output Format: Print the count of odd numbers in every window of size 3, separated by spaces.
Sample Input
7
2 3 4 6 7 8 10

Sample Output
1 2 1 1 1


*/
import java.util.*;
public class Q8{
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
		int count=0;
		
		for(int i=0;i<k;i++){
			if(arr[i]%2!=0){
				count++;
			}
		}
			System.out.println("Even count in window 1 is "+count);
		
		
		for(int i=k;i<arr.length;i++){
			//remove left element
			if(arr[i-k]%2!=0){
				count--;
			}
			//add right element
			if(arr[i]%2!=0){
				count++;
			}
			System.out.println("Even count in window "+(i-k+2)+" is: "+count);
		  }
		}

}