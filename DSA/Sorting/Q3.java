/*
INSERTION SORT
*/

public class Q3
{
   public static void main(String x[])
   {
      int arr[]=new int[]{5,3,4,1,2};
	  System.out.println("\nArray before sort\n");
	  for(int i=0;i<arr.length; i++)
	  { System.out.printf("%d\t",arr[i]);
	  }
	  //apply sorting algorithm
	  for(int i=1; i<arr.length;i++)
	  {
	     int key=arr[i];
		 int j=i-1;
		 while(j>=0 && arr[j]>key)
		 {
		   arr[j+1]=arr[j];
		   j=j-1;
		 }
		 arr[j+1]=key;
	  }
	   System.out.println("\nArray after sort\n");
	  for(int i=0;i<arr.length; i++)
	  { System.out.printf("%d\t",arr[i]);
	  }
   }
}
