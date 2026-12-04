/*
Question 29: Rearrange the array so that even and odd numbers alternate. Assume the number of even and odd elements is equal.
*/

import java.util.*;
public class Q29{
	public static void main(String x[]){
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter size of array:");
		int n = sc.nextInt();
		
		int arr[]=new int[n];
		int arr2[]=new int[n];
		for(int i=0;i<n;i++){
			arr[i]=sc.nextInt();
		}
		
		int evenIndex=0;
		int oddIndex=1;
		
		for(int i=0;i<n;i++){
			if(arr[i]%2==0){
			     if(evenIndex<n){
				arr2[evenIndex]=arr[i];
				evenIndex += 2;
			}
			}else{
			     if(oddIndex<n){
				arr2[oddIndex]=arr[i];
				oddIndex += 2;
			}
		}
		}
		System.out.println("Rearranged array:");
		for(int i=0;i<n;i++){
		System.out.println(arr2[i]+" ");
			
		}
	}	
}