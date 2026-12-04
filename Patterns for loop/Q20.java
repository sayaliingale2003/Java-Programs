/*
Q19. Write a java program to print this pattern.

	*						*
	*	*				*	*
	*		*		*		*
	*			*			*
	*		*		*		*
	*	*				*	*
	*						*

*/
	
		

public class Q20{
  public static void main(String x[]){
    int n=7;
    for(int i=1;i<=n;i++){
      for(int j=1;j<=n;j++){
        if(j==1 || j==n || j==i || j==n-i+1){
          System.out.print("*/t");
        }else{
          System.out.print("/t");
        }
      }
      System.out.println();
    }
  }
}