package tests.com;

import java.util.ArrayList;

public class NumberSystem {

	public static void main(String[] args) {
		ArrayList<Integer> num = new ArrayList<>();
        num.add(3);
        num.add(4);
        if(num.contains(num))
        {
        	num.add(1, 3);
        }else
        {
        	num.add(1, 4);
        }
        for (int integer : num) {
			System.out.println(integer + " ");
		}
	}

}
