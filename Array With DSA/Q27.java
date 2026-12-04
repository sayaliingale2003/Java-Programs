/*
Question 27: Write a java program to count the frequency of each element in a given array.
*/

import java.util.*;
public class Q27{
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter size of array");
		int n=sc.nextInt();
		
		int arr[]=new int[n];
		for(int i=0;i<n;i++){
			arr[i]=sc.nextInt();
		}
		
		for(int i=0;i<n;i++){
			int count=0;
			int k;
			for(k=0;k<i;k++){    //here we have taken k for visited element
				if(arr[i]==arr[k]) 
					break;
			}
			if(k!=i) 
				continue;
			for(int j=0;j<n;j++){
				if(arr[i]==arr[j]){
					count++;
				}
			}
			   System.out.println("Count of"+" "+arr[i]+" "+"is:"+" "+count);
		}
	}
}