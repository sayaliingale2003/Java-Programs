/*
Question 36: Replace each element with its factorial.
*/

import java.util.*;
public class Q36{
    public static void main(String x[]){
	    Scanner sc=new Scanner(System.in);
		
		System.out.println("enter size of array:");
		int n=sc.nextInt();
		
		int arr[]=new int[n];
		int arrFact[]=new int[n];
		for(int i=0;i<n;i++){
			arr[i]=sc.nextInt();
		}
				
		System.out.println("After factorial:");
		
		for(int i=0;i<n;i++){
			int fact=1;
			for(int j=1;j<=arr[i];j++){
			 fact = fact * j;
		}
		arrFact[i]=fact;
		System.out.println(arrFact[i]);

		}
		
	}
}


