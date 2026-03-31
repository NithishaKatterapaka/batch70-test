package com.operators;

public class TestUnaryOp {

	public static void main(String[] args) {
		int a=+10;
		System.out.println(a);
		
		int b=-10;
		System.out.println(b);
		
		int i= 10;
		int j=10;
		
		System.out.println(++i);
		System.out.println(++j);
		System.out.println(i++);
		System.out.println(j++);
		System.out.println(++i);
		System.out.println(j++);
		System.out.println(i++);
		System.out.println(++j);
		
		System.out.println("i value :"+i);
		System.out.println("j value :"+j);

	}

}
