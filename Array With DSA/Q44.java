/*Question 44: Write a program in java to find out the maximum difference between any two elements such that
 larger element appears after the smaller number.
 */
 
 import java.util.*;
 public class Q44{
	 public static void main(String x[]){
		 Scanner sc = new Scanner(System.in);
		 
		 System.out.println("Enter size of array:");
		 int n=sc.nextInt();
		 
		 int arr[]=new int[n];
		 for(int i=0;i<n;i++){
			 arr[i]=sc.nextInt();
		 }
		 
		 int maxdiff=0;
		 int minEle=arr[0];
		 for(int i=1;i<n;i++){
			 if(arr[i]-minEle > maxdiff){
				 maxdiff = arr[i]-minEle;  
				
			 }
			 if(arr[i]<minEle){
				 minEle=arr[i];
			 }
		 }
		         System.out.println("max diff is: " + maxdiff);
	 }
 }
 
 