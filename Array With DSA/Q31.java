/*
Question 31: Replace First and Last Element with 0.
*/

import java.util.*;
public class Q31{
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter size of array");
		int n=sc.nextInt();
		
		int arr[]=new int[n];
		for(int i=0;i<n;i++){
			arr[i]=sc.nextInt();
		}
		
		System.out.println("After replacing :");
		for(int i=0;i<n;i++){
			if(i==0 || i==(n-1)){
				arr[i]=0;
			}
		}
		
		for(int i=0;i<n;i++){
			System.out.println(arr[i]);
		}
	}
}