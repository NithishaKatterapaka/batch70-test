package com.operators;

public class BitwiseOp {

	public static void main(String[] args) {
		int a = 10;
		int b = 20;
		int c = 10;

		System.out.println(a == c || a != b);
          
		System.out.println(true & true);
		System.out.println(true & false);
		System.out.println(false & false);
		System.out.println(false & true);
		System.out.println(" ");
		
		System.out.println(72 & 10);
		System.out.println(36 & 4);
		System.out.println(65 & 6);
		System.out.println(24 & 3);
		System.out.println(" ");
		
		System.out.println(true | true);
		System.out.println(true | false);
		System.out.println(false | false);
		System.out.println(false | true);
		System.out.println(" ");

		System.out.println(72 | 10);
		System.out.println(36 | 4);
		System.out.println(65 | 6);
		System.out.println(24 | 3);
		System.out.println(" ");
		
		System.out.println(true ^ true);
		System.out.println(true ^ false);
		System.out.println(false ^ true);
		System.out.println(false ^ false);
		System.out.println(" ");
		
		System.out.println(72 ^ 10);
		System.out.println(36 ^ 4);
		System.out.println(65 ^ 6);
		System.out.println(24 ^ 3);
		System.out.println(" ");

	}

}
