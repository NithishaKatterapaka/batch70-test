package com.mocktest;

public class Test51 {
	void change(int num) {
		num = num + 10;
	}

	public static void main(String[] args) {
		Test51 obj = new Test51();
		int x = 20;

		obj.change(x);
		System.out.println(x);

	}

}
