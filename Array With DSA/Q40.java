/*
Question 40: Write a Java program to sort a given array in ascending & descending order.
*/

import java.util.*;
public class Q40{
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter size of array:");
		int n=sc.nextInt();
		
		int arr[]=new int[n];
		for(int i=0;i<n;i++){
			arr[i]=sc.nextInt();
		}
		
		//ASCENDING ORDER
		for(int i=0;i<n;i++){			
			  for(int j=0;j<n-i-1;j++){
				  if(arr[j]>arr[j+1]){
					  int temp = arr[j];
					  arr[j]=arr[j+1];
					  arr[j+1]=temp;
				  }
			  }
		}
		System.out.println("Ascending order is :");
		for(int i=0; i<n; i++){
			System.out.println(arr[i] + " ");
			
		}
		
		//DESCENDING ORDER
		for(int i=0;i<n;i++){			
			  for(int j=0;j<n-i-1;j++){
				  if(arr[j]<arr[j+1]){
					  int temp = arr[j+1];
					  arr[j+1]=arr[j];
					  arr[j]=temp;
				  }
			  }
		}
		System.out.println("Descending order is :");
		for(int i=0; i<n; i++){
			System.out.println(arr[i] + " ");
		}
	}
}







