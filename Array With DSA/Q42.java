/*
Question 42: Write a program in java to print next greater elements in a given unsorted array.
 Elements for which no greater element exist, consider next greater element as -1.
 Input:
Array = [5, 3, 10, 9, 6, 13]

Output:
Next Greater Elements = [10, 10, 13, 13, 13, -1]
*/

import java.util.*;
public class Q42{
	public static void main(String x[]){
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter size of array:");
		int n=sc.nextInt();
		
		int arr[]=new int[n];
		for(int i=0;i<n;i++){
			arr[i]=sc.nextInt();
		}
		
		System.out.println("Next greater elements are:");
		for(int i=0;i<n;i++){
			int next=-1;
			for(int j=i+1;j<n;j++){
				if(arr[j]>arr[i]){
					next=arr[j];
					break;
				}
				
				
			}
			System.out.println(next);

		}
		
	}
}


