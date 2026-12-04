/*
Q8. Write a java program to print this pattern.

#
#	*
#	*	#
#	*	#	*
#	*	#	*	#


*/

import java.util.*;
public class Q8{
  public static void main(String x[]){
  Scanner sc = new Scanner(System.in);
  
  int n = 5;
  
  for(int i=1;i<=n;i++){
     
	 for(int j=1;j<=i;j++){
	 
	  if(j%2==0){
	     
		 System.out.print("* ");
		 
		 }else{
		 
		  System.out.print("# ");
}


}
System.out.println();
}
}
}