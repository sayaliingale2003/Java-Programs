/*
Question 21: Given an integer array and a specific element, write a Java program to find the index position of that element
in the array. If the element is not found, print -1.
*/
import java.util.*;
public class Q21{
	public static void main(String x[]){
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter size of array:");
		int n=sc.nextInt();
		
		int arr[]=new  int[n];
		for(int i=0;i<n;i++){
			arr[i]=sc.nextInt();
		}
		
		System.out.println("Enter the element  you want to search");
		int ele=sc.nextInt();
		
		boolean flag=false;
		for(int i=0;i<n;i++){
			if(arr[i]==ele){
				System.out.println("Index is:"+i);
				flag=true;
			}
			
		}
		if(!flag){
				System.out.println("-1");
			}
		
	}
}