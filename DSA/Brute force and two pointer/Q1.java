/*
Example: WAP find the frequency of every element in array and try to solve it using brute force and two pointer 

10   20  30   40  50   10   20   30

Output:
Element 	Frequency Count 
10		         2
20		         2
30	           	 2
40		         1
50		         1


USING BRUTE FORCE
*/

import java.util.*;
public class Q1{
	public static void main(String x[]){
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter size of an array:");
		int n=sc.nextInt();
		
		System.out.println("Enter array values:");
		int arr[]=new int[n];
		for(int i=0;i<arr.length;i++){
			arr[i]=sc.nextInt();
		}
		
		boolean visited[]=new boolean[n];
			
		System.out.println("Element \t Frequency Count");
		for(int i=0;i<arr.length;i++){
			
			if(visited[i]==true){
				continue;
			}
			int count=1;
			
			for(int j=i+1;j<arr.length;j++){
				if(arr[i]==arr[j]){
					count++;
					visited[j]=true;
					
				}
			}
			System.out.println(arr[i]+"\t\t\t"+count);
		}
	}
}
		
		
		