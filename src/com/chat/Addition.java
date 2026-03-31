package com.chat;

public class Addition {

	int a = 10;
	int b = 8;
	int d = a + b;
	int d1 = a - b;
	int d2 = a * b;
	float d3 = a / b;
	int d4 = a % b;

	public static void main(String[] args) {
		System.out.println("Here the Anwsers is:");
		Addition a1 = new Addition();
		System.out.println(a1.d);
		System.out.println(a1.d1);
		System.out.println(a1.d2);
		System.out.println(a1.d3);
		System.out.println(a1.d4);
		
	}

}
