/*
Q83. Write a java program to print this pattern.
	          1  	A	  2	    B	  3  
                 C	   4     D     5  
                    E	  6	    F  
                 7     G     8     H  
              9	    I	  10	J	  11
*/
import java.util.*;
public class Q87{
  public static void main(String x[]){

  char ch=65;
  int num=1;
  int flag=1;
  for(int i=1;i<=5;i++)
  {
  for(int j=1;j<=9;j++)
  {
      if((i+j)%2==0 || i==j || j==9-i && flag==1){
	  if(j<=i ){
	      System.out.print(num++ +"\t");
		  flag=0;
	  }else{
	  	  System.out.print(ch++ +"\t");
		  flag=0;
      }
	  }else{
	     System.out.print("\t");
         flag=1;
	  }
	  }
	  System.out.println();
	  }
	  }
	  }
	  
	  
	  
	  
	  
	  
	  
	  
	