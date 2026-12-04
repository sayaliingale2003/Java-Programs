import java.util.*;
public class Q20{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  System.out.println("Enter a digit:");
  int num=sc.nextInt();
   int sum=0;
   int temp=num;
   while(temp>0){
   int digit=temp%10 ;//last digit
   sum=sum+digit;
   temp= temp/10 ; //remove last digit
   }
   System.out.println("sum of digits is:"+sum);
   }
   }

//can also be done without using temp 
//just use num instead of temp