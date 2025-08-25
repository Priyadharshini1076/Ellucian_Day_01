package tests.com;

import java.util.Scanner;

public class ReverseWord {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		System.out.println("Enter Sentence:");
		String wrd=in.nextLine();
		String[] split_wrd = wrd.split(" ");
		for(int i=split_wrd.length-1;i>=0;i--) {
			System.out.print(split_wrd[i]+" ");
		}
in.close();
	}

}
