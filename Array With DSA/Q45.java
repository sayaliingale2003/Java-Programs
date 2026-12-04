/*
Question 45: Write a program in java to find two elements whose sum is closest to zero.
Input:
Array = [38, 44, 63, -51, -35, 19, 84, -69, 4, -46]

Output:
Pair Closest to Zero = [44, -46]
 
*/
	
	import java.util.*;
public class Q45{
    public static void main(String x[]){
        Scanner sc = new Scanner(System.in);
                
        System.out.println("Enter size of array:");
        int n = sc.nextInt();
        
        int arr[] = new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        
        int minSum = arr[0] + arr[1];
        int num1 = arr[0];
        int num2 = arr[1];
        
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                int sum = arr[i]+arr[j];
                if(Math.abs(sum) < Math.abs(minSum)){
                    minSum = sum;
                    num1 = arr[i];
                    num2 = arr[j];
                }
            }
        }
        
        System.out.println("sum closest to zero is :"+minSum);
        System.out.println("pair :"+ num1 + ", " + num2);
    }
}