/*
Question 24: Write a program in java to rotate an array by N positions ?
Input:
Array = [0, 3, 6, 9, 12, 14, 18, 20, 22, 25, 27]
Position = 4

Output:
Rotated Array = [12, 14, 18, 20, 22, 25, 27, 0, 3, 6, 9]
*/

import java.util.*;
public class Q24{
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter size of array");
        int n=sc.nextInt();
		
		int arr[]=new int[n];
		for(int i=0;i<n;i++){
			arr[i]=sc.nextInt();
		}
		
		System.out.println("Enter index from where array should rotate");
		int k=sc.nextInt();
		k=k%n;
		
		System.out.print("The rotated array is :");
			
		// 1. reverse 0 to k-1
		for(int i=0; i<k/2; i++){
          int temp=arr[i];
          arr[i]=arr[k-1-i];
          arr[k-1-i]=temp;
}
		
		// 2. reverse k to n-1
		for(int i=0; i<(n-k)/2; i++){
          int temp = arr[k+i];
          arr[k+i] = arr[n-1-i];
          arr[n-1-i] = temp;
}
		// 3. reverse 0 to n-1
		for(int i=0; i<n/2; i++){
           int temp=arr[i];
           arr[i]=arr[n-1-i];
           arr[n-1-i]=temp;
}
		for(int i=0;i<n;i++){
			System.out.println(arr[i]);

		}
	}
}




