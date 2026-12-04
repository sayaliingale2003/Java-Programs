//Q57.The chef is watching TV. The current volume of the TV is XX. Pressing the volume up button of the 
//TV remote increases the volume by 1 while pressing the volume down button decreases the volume by 1.
//The chef wants to change the volume from XX to YY. Find the minimum number of button presses required to do so.
//Input Format
//? The first line contains a single integer TT - the number of test cases. Then the test cases follow.
//? The first and only line of each test case contains two integers XX and YY - the initial volume and final volume of the TV.

import java.util.*;
public class Q57{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("press the initial and final volume");
  int initialVol=sc.nextInt();
  int finalVol=sc.nextInt();
  
  int absoluteDiff= finalVol - initialVol;
  System.out.println("The minimum button presses=" + absoluteDiff);
  
  }
  }