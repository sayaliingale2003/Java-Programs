/*
Problem 9: Maximum Element in Every Window
Given: Window size K = 3.
Description: Given an integer array, find the maximum element in every contiguous window of exactly 3 elements.
Input Format:
- The first line contains integer N.
- The second line contains N space-separated integers.
Output Format: Print the maximum element of each window of size 3, separated by spaces.
Sample Input
8
1 3 2 5 4 6 2 7

Sample Output
3 5 5 6 6 7

*/
/*
import java.util.*;
public class Q10{
	public static void main(String x[]){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size of array:");
		int n=sc.nextInt();
		
		int arr[]=new int[n];
		System.out.println("Enter values in array:");
		for(int i=0;i<n;i++){
			arr[i]=sc.nextInt();
		}
		
		int k=3;
		int max=arr[0];
		for(int i=1;i<k;i++){
			if(arr[i]>max){
				max=arr[i];
			}
		}
		System.out.println("max of window 1 is:"+max);
		
		for(int i=k;i<n;i++){
			int start = i-k+1;
			max=arr[start];
			if(arr[start+1]>max){
				max=arr[start];
			}
			
		System.out.println("max of window"+(i-k+2)+"is:"+max);
			
		}
	}
}
*/


import java.util.*;
public class Q10{
    public static void main(String x[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter size of array:");
        int n=sc.nextInt();
        
        int arr[]=new int[n];
        System.out.println("Enter values in array:");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        
        int k=3;
        
        // For each window, find max from scratch
        for(int i=0;i<=n-k;i++){
            int max = arr[i];
            for(int j=i+1;j<i+k;j++){
                if(arr[j] > max){
                    max = arr[j];
                }
            }
            System.out.println("max of window "+(i+1)+" is: "+max);
        }
    }
}