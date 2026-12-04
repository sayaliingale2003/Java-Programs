import java.util.*;
public class Q6{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
   System.out.println("Enter length:");
   float length=sc.nextFloat();
   
   System.out.println("length is:" + length + "cm");
   
   System.out.println("conversion into meter is:");
   float inMeter=length/100;
   System.out.println(inMeter + "m");
   
   
   System.out.println("conversion into kilometer is:");
   float inKiloMeter=length/100000;
   System.out.println(inKiloMeter + "km");
   
   }
   }
   