/*
Question 34: Return the first element that repeats in the array.
*/

import java.util.*;
public class Q34{
	public static void main(String x[]){
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter size of array:");
		int n=sc.nextInt();
		
		int arr[]=new int[n];
		for(int i=0;i<n;i++){
			arr[i]=sc.nextInt();
		}
		
		for(int i=0;i<n;i++){
			for(int j=i+1;j<n;j++){
				if(arr[i]==arr[j]){
				System.out.println("1st repeating element is:"+arr[i]);
				return;
				}
			}	
		}	
	}
	}
	
	