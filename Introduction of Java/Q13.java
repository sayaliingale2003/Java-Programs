//CI = P(1 + R/100)^T ? P
import java.util.*;
public class Q13{
  public static void main(String x[]){
  Scanner sc = new Scanner(System.in);
  System.out.println("Enter principal amount:");
  double principal = sc.nextInt();
  
  
  System.out.println("Enter rate :");
  double rate = sc.nextInt();
  
  
  System.out.println("Enter time :");
  double time = sc.nextInt();
  
  double Amount = principal * Math.pow((1+rate/100),time) ;
  double compoundInterest = Amount-principal;
  System.out.println("Compound Interest is:" + compoundInterest);
  }
  }