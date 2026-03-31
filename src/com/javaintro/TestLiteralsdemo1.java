package com.javaintro;

public class TestLiteralsdemo1 {

	public static void main(String[] args) {
		System.out.println("main method started!!");

		// int a = null;invalid //Type cannot convert to int null is a
//		literals, We can store for only object data types whenever we dont want change any values
//		The purpose is whenever we want to change the value later we can give string with null for any object data type
//		collection of characters storing into a double quotes will consider as string
//null true and false looks like a keywords but not		
		String s = null;
		Integer i1 = null;
		TestLiteralsdemo1 t1 = null;
//		String s = null;
//		Integer i1 = "null";//Type mismatch: cannot convert from String to Integer
		
		t1 = new TestLiteralsdemo1();
		

		// in boolean we can store either true false nothing else.
		boolean boo = true;
		boolean boo1 = false;

		if (boo) {
			System.out.println("Good Morning guys have a nice day!!");
		}
		if (boo) {
			System.out.println("Good Afternoon!!");
		}
//		
		String s1 = "Srikanth";// string literals-->SCP:String Constant Pool
		String s2 = "Srikanth";
		String s3 = new String("Srikanth");// Heap area directly
		System.out.println(s1 == s2);// true
		System.out.println(s1 == s3);// false
		System.out.println(s1.equals(s2));
		System.out.println(s1.equals(s3));
//		character can store 0 o 65535
		char c1 = 'a';// Single Quote characters
		char c2 = 65;
		char c3 = '\u0040';
		char c4 = 126;
		char c5 = 1234;// Junk characters
	}

}
