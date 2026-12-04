import java.util.*;
public class Q17{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  System.out.println("Enter sec");
  int sec=sc.nextInt();
  
  
  int min=sec/60;
  int remainingSec = sec/60==0 ? min : sec%60;
  System.out.println("sec to min:" + min +"minute" +" "+ remainingSec +"sec");
  
  int hrs=sec/3600;
  int remainingMin=sec/3600==0 ? hrs : min%3600;
  System.out.println("sec to min:" + min +"hrs" +" "+ remainingMin +"min"+ remainingSec +"sec");
  
  }
  }