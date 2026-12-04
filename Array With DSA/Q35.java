/*
Question 35: Create a new array where each element is the square of the original.
*/

import java.util.*;
public class Q35{
    public static void main(String x[]){
	    Scanner sc=new Scanner(System.in);
		
		System.out.println("enter size of array:");
		int n=sc.nextInt();
		
		int arr[]=new int[n];
		int newArr[]=new int[n];
		for(int i=0;i<n;i++){
			arr[i]=sc.nextInt();
		}
		
		System.out.println("After square:");
		for(int i=0;i<n;i++){
			 newArr[i] = arr[i] * arr[i];
			
			System.out.println(newArr[i]);
		}
		
	}
}

