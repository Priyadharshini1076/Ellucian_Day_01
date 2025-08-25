package tests.com;

import java.util.Scanner;

public class RemoveDuplicate {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		System.out.println("Enter string:");
		String str = in.nextLine().toLowerCase();
		String result="";
		for(int i=0;i<str.length();i++) {
			char c = str.charAt(i);
			if(result.indexOf(c)==-1) {
				result=result+c;
			}
		}
		System.out.println(result);
	}

}
