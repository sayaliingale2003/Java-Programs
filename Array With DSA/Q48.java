/*
Question 48: Write a java program to merge of two given array.
*/

import java.util.*;
public class Q48{
	public static void main(String x[]){
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter size of array:");
		int n= sc.nextInt();
		
		System.out.println("Enter values in array 1");
		
		int arr1[]=new int[n];
		for(int i=0;i<n;i++){
			arr1[i]=sc.nextInt();
		}
		
        System.out.println("Enter values in array 2"); 
		
		int arr2[]=new int[n];
		for(int i=0;i<n;i++){
			arr2[i]=sc.nextInt();
		}
		
		int newArr[]=new int[2*n];

		for(int i=0;i<n;i++){
			newArr[i] = arr1[i];
		}
		for(int i=0;i<n;i++){
			newArr[n+i] = arr2[i];
		}
		System.out.print("merged array:");
		for(int i=0;i<2*n;i++){
			System.out.print(newArr[i]+" ");
		}
		
	}
}


