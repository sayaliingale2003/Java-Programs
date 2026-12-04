/*
BUBBLE SORTING
The only diff between bubble & selection sorting is in selection sorting we use two variable i.e i&j for comparision but 
int buuble sort we only use single variable i.e j for comparing adjacent elements
*/



import java.util.*;
public class Q2
{
   public static void main(String x[])
   {
      int arr[]=new int[5];
	  Scanner xyz = new Scanner(System.in);
	  System.out.println("Enter five values in array");
	  for(int i=0; i<arr.length; i++)
	  {
	     arr[i]=xyz.nextInt();
	  }
	  System.out.println("\nDisplay array before sorting\n");
	  for(int i=0;i<arr.length; i++)
	  {
	   System.out.printf("%d\t",arr[i]);
	  }
	  //apply sorting logics 
	  for(int i=0; i<(arr.length-1); i++)
	  {
	     for(int j=0;j<(arr.length-i-1); j++)
		 {
		     if(arr[j]>arr[j+1])
			 {
			    int temp=arr[j];
				arr[j]=arr[j+1];
				arr[j+1]=temp;
			 }
		 }
	  }
	  System.out.println("\ndisplay array after sorting\n");
	  for(int i=0;i<arr.length; i++)
	  {
	   System.out.printf("%d\t",arr[i]);
	  }
   }
}

