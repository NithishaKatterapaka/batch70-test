package com.chat;

public class Even {
	int num = 10;
	boolean result = (num % 2 == 0);

	public static void main(String[] args) {
		System.out.println("main method started");
		Even e = new Even();
		System.out.println(e.result);

	}

}
