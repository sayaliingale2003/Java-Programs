import java.util.*;
public class Q8{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("Give temp in celcius:");
  float celTemp=sc.nextFloat();
  
  System.out.println("conversion from celcius to fahrenheit:");
  float fahrenheitTemp=(celTemp * 9 / 5) + 32;
  System.out.println(fahrenheitTemp + "f");  
  
  }
  }