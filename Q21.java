import java.util.*;
public class Q21{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  System.out.println("enter a number:");
  int num=sc.nextInt();
  
  int hundreds=num/100;
  int tens=(num/10)%10;
  int units=num%10;
  
  int reverse = hundreds + tens*10 + units*100;
  System.out.println("Reverse of" +" "  + num + "is" +" " + reverse);
  }
}
  //123
 
	  