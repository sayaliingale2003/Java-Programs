/*
Question 26: Write a java program to count all pairs of elements in an array whose sum is equal to a given number.
Input:
Array = [1, 5, 7, -1, 5]
Sum = 6

Output:
Number of Pairs = 3
*/

import java.util.*;
public class Q26{
	public static void main(String x[]){
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter size of array");
		int n=sc.nextInt();
		
		int arr[]=new int[n];
		for(int i=0;i<n;i++){
			arr[i]=sc.nextInt();
		}
		
		System.out.println("Enter the sum you want:");
		int sum=sc.nextInt();
		int pairs=0;
		for(int i=0;i<n;i++){
			for(int j=i+1;j<n;j++){
				if(arr[i]+arr[j]==sum){
					pairs++;
				}
			}
		}
		System.out.println("The no.of pairs of sum"+sum+" "+"is"+pairs);
		
	}
}