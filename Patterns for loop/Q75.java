/*
Q71. Write a java program to print this pattern.

				1
			A	B	C
		2	3	4	5	6
	D	E	F	G	H	I	J
7	8	9	10	11	12	13	14	15

*/

import java.util.*;
public class Q75{
  public static void main(String x[]){
  

 int n = 5;
        int num = 1;
        char letter = 'A';

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= 15; j++) {

                if (j >= 6 - i && j <= 4 + i) {
                    if (i % 2 == 0) {
                        System.out.print(letter++ + "\t");
                    } else {
                        System.out.print(num++ + "\t");
                    }
                } else {
                    System.out.print("\t");
                }
            }
            System.out.println();
        }
    }
}