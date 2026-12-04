/*Q75. Write a java program to print this pattern.

									A
                            1	2	1
                    A	B	C	B	A
            1	2	3	4	3	2	1
    A	B	C	D	E	D	C	B	A


*/
	 
    import java.util.*;
public class Q78{
  public static void main(String x[]){
    for(int i=1;i<=5;i++){
      char ch='A';
      int num=1;
      for(int j=1;j<=9;j++){
        if(j <= 10 - (2*i)){
          System.out.print("\t");
        }else{
          // pattern part - j is 10-2*i+1 to 9
          if(i%2==1){
            System.out.print(ch + "\t");
            if(j < 10 - i) ch++;
            else ch--;
          }else{
            System.out.print(num + "\t");
            if(j < 10 - i) num++;
            else num--;
          }
        }
      }
      System.out.println();
    }
  }
}