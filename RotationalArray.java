package tests.com;

import java.util.Scanner;

public class RotationalArray {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		System.out.println("Enter array length:");
		int n=in.nextInt();
		int[] arr = new int[n];
		System.out.println("Enter elements:");
		for(int i=0;i<n;i++) {
			arr[i]=in.nextInt();
		}
		System.out.println("Enter rotations:");
		int k = in.nextInt();
		k=k%n;
		for(int r=0;r<k;r++) {
			int last = arr[n-1];
			for(int j=n-1;j>0;j--) {
				arr[j]=arr[j-1];
			}
		
		arr[0]=last;
		}
		System.out.println("Rotated array:");
		for (int i : arr) {
			System.out.print(i+" ");
		}
	}

}
