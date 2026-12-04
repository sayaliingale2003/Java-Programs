import java.util.*;
public class Q12{
   public static void main(String x[]){
   Scanner sc=new Scanner(System.in);
   
   System.out.println("Enter principal:");
   int principal=sc.nextInt();
   
   System.out.println("Enter rate:");
   int rate=sc.nextInt();
   
   System.out.println("Enter time:");
   int time=sc.nextInt();
   
   int simpleInterest=(principal*rate*time)/100;
   System.out.println("simple interest is:" + simpleInterest);
   }
   }