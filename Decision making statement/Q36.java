//Question 36: Write a Java program to check whether a person is a Child, Teenager, Adult, or Senior Citizen based on the given age.
//Age < 13: Category = Child
//Age >= 13 and Age <= 19: Category = Teenager
//Age >= 20 and Age <= 59: Category = Adult
//Age 60+: Category = Senior

import java.util.*;
public class Q36{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("Enter your age");
  int age=sc.nextInt();
  
  if(age<13){
  System.out.println("you are Child");
  }
  else if(age>=13 && age<=19){
  System.out.println("you are Teenager");
  }
   else if(age>=20 && age<=59){
  System.out.println("you are Adult");
  }
   else if(age>=60){
  System.out.println("you are Senior");
  }
  else{
	  System.out.println("enter proper age");
  }
  
  }
  
}