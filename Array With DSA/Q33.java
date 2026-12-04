/*
Question 33: Check whether the given array is a palindrome.
*/

import java.util.*;
public class Q33{
	public static void main(String x[]){
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter size of array");
		int n=sc.nextInt();
		
		int arr[]=new int[n];
		for(int i=0;i<n;i++){
			arr[i]=sc.nextInt();
		}
		
		boolean flag=true;//palindrome
		for(int i=0;i<n;i++){
			if(arr[i]!=arr[n-i-1]){
				flag=false;
				break;
			}
	}
	if(flag){
		System.out.println("Array is palindrome");
	}else{
		System.out.println("Array is not palindrome");
		
	}
	}
}
	