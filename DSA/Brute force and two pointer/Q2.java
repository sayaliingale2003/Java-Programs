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


USING TWO POINTER APPROACH
*/

import java.util.*;
public class Q2{
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter size of an array:");
		int n=sc.nextInt();
		
		System.out.println("Enter array values:");
		int arr[]=new int[n];
		for(int i=0;i<arr.length;i++){
			arr[i]=sc.nextInt();
		}
		
		Arrays.sort(arr);
        int count = 1;
		
		System.out.println("Element \t Frequency Count");
		
		for(int i=1;i<n;i++){
			
			if(arr[i]==arr[i-1]){
				count++;				
			}else{
				 System.out.println(arr[i-1]+"\t\t\t"+count); //here we are printing till i-1 that is last second element
                 count = 1;
			}
		}
			System.out.println(arr[n-1]+"\t\t\t"+count);   //this line prints the last element
		
	}
}