import java.util.*;
public class Q11{
  public static void main(String x[]){
  Scanner sc=new  Scanner(System.in);
  System.out.println("Enter marks of 5 subjects:");
  int s1=sc.nextInt();
  int s2=sc.nextInt();
  int s3=sc.nextInt();
  int s4=sc.nextInt();
  int s5=sc.nextInt();
  
  
  int totalMarks = s1+s2+s3+s4+s5;
  int percentage = totalMarks/5;
  System.out.println("totalMarks are:" + totalMarks);
  System.out.println("percentage is:" + percentage);
  }
  }