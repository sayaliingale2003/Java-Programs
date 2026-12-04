/*
Question 30: Replace All Elements Divisible by 3 with -1.
*/

import java.util.*;
public class Q30{
	public static void main(String x[]){
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter size of array:");
		int n = sc.nextInt();
		
		int arr[]=new int[n];
		for(int i=0;i<n;i++){
			arr[i]=sc.nextInt();
		}
		
		System.out.println("Array after placing -1:");
		for(int i=0;i<n;i++){
			if(arr[i]%3==0){
				arr[i]=-1;
			}
		}
		for(int i=0;i<n;i++){
				System.out.println(arr[i]);
			
		}
		
	}
}