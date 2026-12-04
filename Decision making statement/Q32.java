//Q32.  An automobile company manufactures two-wheelers (TW) and four-wheelers (FW). 
//The company manager wants to determine how many two-wheelers and four-wheelers should be manufactured based on the following data:
//- Total number of vehicles = V
//- Total number of wheels = W
//Find the number of two-wheelers and four-wheelers using the given values.

import java.util.*;
public class Q32{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("Enter Total number of vehicles");
  int V=sc.nextInt();
  System.out.println("Enter Total number of wheels");
  int W=sc.nextInt();
  
  int TW = (W/2) - (V/2);
  int FW = V - TW;

System.out.println("TW="+ TW); 
System.out.println("FW="+ FW);  
   
  }
}