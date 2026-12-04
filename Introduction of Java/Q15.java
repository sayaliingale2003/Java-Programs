import java.util.*;
public class Q15{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  int a=9;
  int b=10;
  System.out.println("num before swap:"+"a="+a+" " + "b="+b);
   a=a*b;  //a = 90
   b=a/b;  //b = 90/10 =9
   a=a/b;  //a = 90/9 = 10
  System.out.println("num after swap:"+"a="+a+" " + "b="+b);
  
  }
  }
  
  //same program with different logic can be
  
  // a=a+b;
  // b=a-b;
  // a=a-b;