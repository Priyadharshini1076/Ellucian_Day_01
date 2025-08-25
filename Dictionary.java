package tests.com;

import java.util.Scanner;

public class Dictionary {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		System.out.println("input:");
		String str = in.nextLine();
		String[] arr = {"i","like","sam","sung","samsung","mobile","ice","cream","icecream","man","go","mango"};
		boolean found = false;
		String val = "";
		
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr.length;j++) {
				String combined = arr[i]+arr[j];
				String combined1 = arr[i]+" "+arr[j]+" ";
				if(str.equals(combined)) {
					val=combined1;
					found = true;
				}
			}
		}
		if(found) {
			System.out.println(val);
		}
		else
		{
			System.out.println("NO");
		}
	}

}
