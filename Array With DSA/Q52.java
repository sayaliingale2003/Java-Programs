/*
Question 52: Write a java program to display top three value from array.
*/

import java.util.*;
public class Q52{
	public static void main(String x[]){
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter size of array:");
		int n=sc.nextInt();
		
		int arr[]=new int[n];
		for(int i=0;i<n;i++){
			arr[i]=sc.nextInt();
		}
		
		int max=Integer.MIN_VALUE;
		int smax=Integer.MIN_VALUE;
		int tmax=Integer.MIN_VALUE;
		for(int i=0;i<n;i++){
			if(arr[i]>max){
				tmax=smax;
				smax=max;
				max=arr[i];
			}else if(arr[i]>smax && arr[i]!=max ){
				tmax=smax;
				smax=arr[i];
			}else if(arr[i]>tmax && arr[i]!=smax && arr[i]!=max){
				tmax=arr[i];
			}
		}
		
			System.out.println("max ele is:"+max);
			System.out.println("second max ele is:"+smax);
			System.out.println("third max ele is:"+tmax);
		
	}
	}