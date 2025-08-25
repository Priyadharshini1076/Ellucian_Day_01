package tests.com;

import java.util.Arrays;
import java.util.Scanner;

public class Anagram {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		System.out.println("Enter String1:");
		String str = in.nextLine();
		System.out.println("Enter String2:");
		String str1 = in.nextLine();
		str = str.toLowerCase();
		str1=str1.toLowerCase();
		char[] arr1=str.toCharArray();
		char[] arr2=str1.toCharArray();
		Arrays.sort(arr1);
		Arrays.sort(arr2);
		if(Arrays.equals(arr1, arr2)) {
			System.out.println("YES");
		}else {
			System.out.println("NO");
		}
		in.close();
	}

}
