/*
Question 32: Replace all elements in the array that are multiples of 5 with the number 5 itself.
*/

import java.util.*;
public class Q32{
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter size of array:");
		int n=sc.nextInt();
		
		int arr[]=new int[n];
		for(int i=0;i<n;i++){
			arr[i]=sc.nextInt();
		}
		
		System.out.println("After replacing:");
		for(int i=0;i<n;i++){
			if(arr[i]%5==0){
				arr[i]=5;
			}
		}
		
		for(int i=0;i<n;i++){
			System.out.println(arr[i]);
		}
	}
	}