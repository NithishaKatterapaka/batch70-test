package com.lmethodsanguagefundamentals;

public class MethodDemo2 {

	byte rank() {
		byte b = 3;
		return b;
	}

	short weight() {
		short b1 = 35;
		return b1;

	}

	int age() {
		int a = 22;
		return a;
	}

	long height() {
		int s = 4;

		return s;

	}

	float marks() {
		int f = 97;
		return f;
	}

	double mobilenumber() {
		int d = 724124677;
		return d;
	}

	char surname() {
		char c = 'K';

		return c;
	}

	String name() {
		String s1 = "Nithisha";
		return s1;
	}

	String name1() {
		String s2 = "Yellaiah";
		return s2;
	}

	String name2() {
		String s3 = "Pushpa";
		return s3;
	}

	static String name3() {
		String s4 = "Manusha";
		return s4;
	}

	public static void main(String[] args) {
		MethodDemo2 m = new MethodDemo2();
//		byte value= m.greet();

		System.out.println("Sur name is:" + m.surname());
		System.out.println("Student Name is:" + m.name() );
		System.out.println("Father Name  is:" + m.name1()  );
		System.out.println("Mother Name is:" + m.name2() );
		System.out.println("Sister Name is:" + name3() );
		System.out.println("Age is :" + m.age());
		System.out.println("Height is :" + m.height());
		System.out.println("Weight is :" + m.weight());
		System.out.println("Marks is :" + m.marks());
		System.out.println("Rank is :" + m.rank());
		System.out.println("Mobile Number is :" + m.mobilenumber());
	}
}