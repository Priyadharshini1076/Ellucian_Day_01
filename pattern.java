package tests.com;

import java.util.Scanner;

public class pattern {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		System.out.println("Enter n value:");
	  int n=in.nextInt();
      for(int i=1;i<=n;i++) {
    	  int v=i;
    	  for(int j=0;j<=n-i;j++) {
    		  System.out.print(v + " ");
    		  v=v+(n-j);
    		  }
    	   System.out.println();
      }
      
	}

}
