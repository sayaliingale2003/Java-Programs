/*
SELECTION SORT
*/

import java.util.*;
public class Q1{
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Entersize of array");
		int n=sc.nextInt();
		
		int arr[]=new int[n];
		for(int i=0;i<n;i++){
			arr[i]=sc.nextInt();
		}
		System.out.println("\nDisplay array before sorting\n");
	    for(int i=0;i<arr.length; i++)
	    {
	     System.out.printf("%d\t",arr[i]);
	    }

		
		for(int i=0;i<n;i++){
			int minIndex=i;
			
			for(int j=i+1;j<n;j++){
				if(arr[j]<arr[minIndex]){
					minIndex=j;
				}
			}
			if(i!=minIndex){
				int temp=arr[i];
				arr[i]=arr[minIndex];
				arr[minIndex]=temp;
			}
		}
		System.out.println("\nSorted array\n");
		for(int i=0;i<n;i++){
			System.out.print(arr[i]+",");
		}
	}
}