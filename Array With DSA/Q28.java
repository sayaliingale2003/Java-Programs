/*
Question 28: Write a java program to find the union array of two unsorted arrays.
*/

import java.util.*;
public class Q28{
	public static void main(String x[]){
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter size  of array:");
		int n=sc.nextInt();
		
		System.out.println("Enter values of 1st array:");
		int arr1[]=new int[n];
		for(int i=0;i<n;i++){
			arr1[i]=sc.nextInt();
		}
		
		System.out.println("Enter values of 2nd array:");		
		int arr2[]=new int[n];
		for(int i=0;i<n;i++){
			arr2[i]=sc.nextInt();
		}
		
		System.out.println("Union array:");
		for(int i=0;i<n;i++){
			for(int j=0;j<n;j++){
				if(arr1[i]==arr2[j]){
				
				break;
			}
			if(arr1[i]!=arr2[j]){
				arr1[i+1]=arr2[j];
				System.out.println(arr1[i]);
			}
			
		}
		
	}
}
}


/*

//UNION OF SORTED ARRAY
import java.util.*;
public class Q28{
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter size of array:");
		int n=sc.nextInt();
		
		int arr[]=new int[n];
		for(int i=0;i<n;i++){
			arr[i]=sc.nextInt();
		}
		
		
		System.out.println("Union of arrays is:");
		int removeDup=0;
		for(int i=1;i<n;i++){
			if(arr[removeDup]!=arr[i]){
				removeDup++;
				arr[removeDup]=arr[i];
			}
		}
		
		for(int i=0;i<n;i++){
			System.out.println(arr[i]);
		}
		
		
		
	}
}
*/