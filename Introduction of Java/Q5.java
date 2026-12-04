import java.util.*;
public class Q5{
  public static void main(String x[]){
  Scanner sc =new Scanner(System.in);
  System.out.println("Enter radius of circle:");
  int r=sc.nextInt();
  
  int diameter=2*r;
  System.out.println("diameter of circle is:" + diameter);
  
  double area=3.14*r*r;
   System.out.println("area of circle is:" + area);
   
  double circumference=2*3.14*r;
   System.out.println("circumference of circle is:" + circumference);
   
   }
   }