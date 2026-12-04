/*
Question 51: Write a java program to take input array from user and perform all operations in array.

Input:
Array = [5732, 8659, 2534, 9625, 7354, 1325]

Output:
Ascending Digits = [2357, 5689, 2345, 2569, 3457, 1235]
Descending Digits = [7532, 9865, 5432, 9652, 7543, 5321]
Sum of Digits = [17, 28, 14, 22, 19, 11]

*/

import java.util.*;
public class Q51{
	public static void main(String x[]){
		Scanner sc=new Scanner(System.in);
		
	    System.out.println("Enter size of array:");
		int n=sc.nextInt();
		
		int arr[]=new int[n];
		for(int i=0;i<n;i++){
			arr[i]=sc.nextInt();
		}
		
		//ASCENDING ORDER
		for(int i=0;i<n;i++){			
			  for(int j=0;j<n-i-1;j++){
				  if(arr[j]>arr[j+1]){
					  int temp = arr[j];
					  arr[j]=arr[j+1];
					  arr[j+1]=temp;
				  }
			  }
		}
		System.out.println("Ascending order is :");
		for(int i=0; i<n; i++){
			System.out.println(arr[i] + " ");
			
		}
		
		//SUM OF DIGITS
		System.out.println("Sum of digits is:");
		for(int i=0;i<n;i++){
			int sum=0;
			int num=arr[i];
				
            while(num>0){
                sum += num%10;
                num/=10;
            }
            System.out.println(sum+" ");
			
		}
		
		//DESCENDING ORDER
		for(int i=0;i<n;i++){			
			  for(int j=0;j<n-i-1;j++){
				  if(arr[j]<arr[j+1]){
					  int temp = arr[j+1];
					  arr[j+1]=arr[j];
					  arr[j]=temp;
				  }
			  }
		}
		System.out.println("Descending order is :");
		for(int i=0; i<n; i++){
			System.out.println(arr[i] + " ");
		}
		
		
		
	}
	}