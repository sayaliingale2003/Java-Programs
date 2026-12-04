/*
Question 50: Write a java program to find unique value in this given array.
Input:
Array = [1, 2, 3, 5, 1, 5, 20, 2, 12, 10]

Output:
Unique Elements = [3, 20, 12, 10]
*/

import java.util.*;
public class Q50{
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter size of array:");
		int n=sc.nextInt();
		
		int arr[]=new int[n];
		for(int i=0;i<n;i++){
			arr[i]=sc.nextInt();
		}
		
		System.out.println("Unique values are:");
		
		for(int i=0;i<n;i++){
			boolean isUnique=true;
			for(int j=0;j<n;j++){
				if(i!=j && arr[i]==arr[j]){
					isUnique=false;
                    break;
				}
			}
			if(isUnique){
			System.out.println(arr[i]);
		}
		}
		
	}
}




