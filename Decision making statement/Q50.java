//Question 50: There is a group of NN friends who wish to enroll in a course together. The course has a maximum capacity 
//of MM students that can register for it. If there are KK other students who have already enrolled in the course,
// determine if it will still be possible for all the NN friends to do so or not.
//Input Format
//• The first line contains a single integer TT - the number of test cases. Then the test cases follow.
//• Each test case consists of a single line containing three integers NN, MM and KK - the size of the friend group,
// the capacity of the course and the number of students already registered for the course.
//• Output Format
//• For each test case, output Yes if it will be possible for all the NN friends to register for the course. Otherwise output No.
//• You may print each character of Yes and No in uppercase or lowercase (for example, yes, yEs, YES will be considered identical).

import java.util.*;
public class Q50{
  public static void main(String x[]){
  Scanner sc=new Scanner(System.in);
  
  System.out.println("enter the no. of friends");
  int NN = sc.nextInt();
  System.out.println("enter the maximum capacity of students");
  int MM = sc.nextInt();
  System.out.println("enter the no. of students who have already enrolled");
  int KK = sc.nextInt();
  
  int remainingSeats = MM - KK;
  
  if(remainingSeats!=0 && remainingSeats >= NN){
  System.out.println(NN + " friends can enroll");
  }else{
   System.out.println(NN + " friends can not enroll");
  }
  
  }
  }