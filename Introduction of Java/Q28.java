//Question 28 : Write a Java program to calculate the net salary of an employee.

//Basic = 20000 , HRA = 10% , DA = 5% , Tax = 2%

import java.util.*;
public class Q28{
  public static void main(String x[]){
  Scanner sc = new Scanner(System.in);
  
  System.out.println("enter abasic salary");
  int basicSalary=sc.nextInt();
  
  int HRA = basicSalary*10/100;
  System.out.println("HRA is:" + HRA);
  int DA = basicSalary*5/100;
  System.out.println("DA is:" + DA);
  int Tax = basicSalary*2/100;
  System.out.println("Tax is:" + Tax);
  
  int netSalary = basicSalary + HRA + DA - Tax;
  System.out.println("netSalary is:" + netSalary);


}
}


