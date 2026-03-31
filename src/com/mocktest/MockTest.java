package com.mocktest;

public class MockTest {

	static void greet() {
		System.out.println("Static method called");

	}

	public static void main(String[] args) {
		System.out.println("Main method started");
		MockTest m = new MockTest();
		greet();
		m.book();
	}

	void book() {
		System.out.println("Instance method called");

	}

}