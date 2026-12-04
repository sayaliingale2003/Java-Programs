//Question 26 : Write a Java program to check whether a number is a Spy number.
//spy num = sum of all digits = product of all digits
//123 = 1+2+3 = 6  1*2*3= 6 : 123 is a spy num

import java.util.*;
public class Q26{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("enter a number:");
   int num=sc.nextInt();
  
  int hundreds=num/100;
  System.out.println("hundreds digit is:"+ hundreds);
  int tens=(num/10)%10;
  System.out.println("tens digit  is:"+ tens);
  int units=num%10;
  System.out.println("units digit  is:"+ units);
   
   int sum=hundreds+tens+units;
    System.out.println("sum is:" + sum);
  int product=hundreds*tens*units;
    System.out.println("product is:" + product);
   
  if(sum==product){
	   System.out.println("num is spy");
   }else{
	    System.out.println("num is not spy");
	   
   }
  }
  }
  
  
  //WE CAN ALSO DO BY FOLLOWING CODE
  
  
  
  //import java.util.*;

//public class Q26 {
 //   public static void main(String x[]) {
  //      Scanner sc = new Scanner(System.in);

       // System.out.println("Enter a number:");
        //int num = sc.nextInt();

   //     if (num > 0) {
   //         int d1 = num % 10;
     //       int d2 = (num / 10) % 10;
       //     int d3 = (num / 100) % 10;
         //   int d4 = (num / 1000) % 10;

           // int sum = d1 + d2 + d3 + d4;
          //  int product = d1 * d2 * d3 * d4;

           // System.out.println("Sum = " + sum);
         //   System.out.println("Product = " + product);
        //} else {
      //      System.out.println("Number is less than or equal to 0");
     //   }
    //}
//}

  