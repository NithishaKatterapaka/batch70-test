package com.mocktest;

//Same method name
// Different parameter type
public class Test52 {

//	Whole numbers → int (default)
//	Decimal numbers → double (default)
	static void show(int a) {
		System.out.println("int");
	}

	static void show(long a) {
		System.out.println("long");
	}

	public static void main(String[] args) {
		show(10);
		show(10);

	}

}
