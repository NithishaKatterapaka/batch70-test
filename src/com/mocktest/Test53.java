package com.mocktest;

//Java uses widening type promotion.
//Widening order:
//Java chooses the closest match in widening hierarchy.
//int → long → float → double
public class Test53 {
	static void show(float a) {
		System.out.println("float");
	}

	static void show(double a) {
		System.out.println("double");
	}

	public static void main(String[] args) {
		show(10);
	}

}
