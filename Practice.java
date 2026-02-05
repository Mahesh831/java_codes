package com.java.methods;

public class Practice {
	int total;

	int add(int[] nums) {
		for (int x : nums) {
			total = total + x;
		}
		return total;

	}

	public static void main(String args[]) {

		int arr[] = { 22, 33, 44, 55 };
		Practice pt = new Practice();
		int result = pt.add(arr);
		System.out.println(result);

	}

}
