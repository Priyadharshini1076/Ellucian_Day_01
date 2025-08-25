package tests.com;

import java.util.Scanner;

public class alphabat {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		System.out.println("Enter a number:");
		int n = in.nextInt();
		StringBuilder val = new StringBuilder();
        while(n>0) {
        	n--;
        	char c = (char)('A'+ (n%26));          
            val.insert(0,c);
            n/=26;
        }
        System.out.println(val);
        }
}
