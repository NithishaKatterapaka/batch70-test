package com.javaintro;

//methods
public class TestDemo5 {

	public static void show() {

		System.out.println("show method called");
		System.out.println("show method called");
		System.out.println("show method called");
	}

	public static void main(String[] args) {

		System.out.println("main method started");
		TestDemo5 t = new TestDemo5();

//	calling instance method
		t.hello();

//		calling the methods
		show();
		System.out.println("main method ended");
	}

	public void hello() {
		System.out.println("hello method called");
		System.out.println("hello method called");
		System.out.println("hello method called");
	}

}
