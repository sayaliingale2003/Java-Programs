/*
Question 25: Move all zeros in an array to the end while maintaining the relative order of non-zero elements.
Input:
Array = [0, 1, 0, 3, 12]

Output:
Array = [1, 3, 12, 0, 0]

*/

import java.util.*;
public class Q25{
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter size of array:");
		int n=sc.nextInt();
		
		int arr[]=new int[n];
		for(int i=0;i<n;i++){
			arr[i]=sc.nextInt();
		}
		
		System.out.println("After moving zeros");

		for(int i=0;i<n;i++){
			if(arr[i]!=0){
				System.out.println(arr[i]);
			}
		}
			
		for(int i=0;i<n;i++){
			if(arr[i]==0){
				System.out.println(arr[i]);
			
		}
		}
	}
}