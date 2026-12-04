import java.util.*;
public class Q14{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  int a=5;
  int b=7;
   System.out.println("num before swap:" + "a="+ a +" " + "b=" + b);
   
  int temp=0;
  temp=a;
  a=b;
  b=temp;
  
  System.out.println("num after swap:"  + "a="+ a +" " + "b=" + b);
  
  }
  }