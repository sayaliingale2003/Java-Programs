/*

Maximum subarray sum

*/

import java.util.*;
public class Q1{
	public static void main(String x[]){
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter size of array:");
		int n=sc.nextInt();
		int arr[]=new int[n];
		
		System.out.println("Enter values in array:");
		
		for(int i=0;i<n;i++){
			arr[i]=sc.nextInt();
		}
		
		int sum=arr[0];
		int maxSum=arr[0];
		
		for(int i=1;i<arr.length;i++){
			if(sum>=0){
				sum += arr[i];
		}else{
			sum = arr[i];
		}
		if(sum>maxSum){
			maxSum=sum;
		}
		}
		System.out.println("max sum is:"+maxSum);
	}
}
		