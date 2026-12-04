/*
Question 39: Write a program in java to find the smallest missing element from a sorted array?
*/

import java.util.*;
public class Q39{
	public static void main(String x[]){
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter size of array:");
		int n= sc.nextInt();
		
		int arr[]=new int[n];
		for(int i=0;i<n;i++){
			arr[i]=sc.nextInt();
		}
		
		int num=1;
		for(int i=0;i<n;i++){
			if(arr[i]!=num){
				System.out.println("1st missing:"+num);
				break;
			
			}
			num++;
			}
	}
}


