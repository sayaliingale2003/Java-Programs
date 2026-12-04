import java.util.*;
public class Q7{
  public static void main(String x[]){
  
  Scanner sc=new Scanner(System.in);
  
  System.out.println("Give temperature in fahrenheit:");
  float fahrenTemp=sc.nextFloat();
   
   System.out.println("Conversion from fahrenheit to celcius is:");
   float celcius=(fahrenTemp - 32) * 5 / 9;
    System.out.println(celcius);
   }
   }