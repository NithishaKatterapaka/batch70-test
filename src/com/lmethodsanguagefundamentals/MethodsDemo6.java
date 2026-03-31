package com.lmethodsanguagefundamentals;

import java.util.Scanner;

public class MethodsDemo6 {

	static String showName(String name) {

		return name +"-India";
	}

	static int getAge(int age) {
		return age;
	}

	static char getGender(char c) {
		return c;
	}
	static int method1() {
		return 'A';
	}
	
	static char method2() {
		int a= 65;
		return  (char)a;
	}

	public static void main(String[] args) {

		System.out.println("Main method Started");

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Age:");
		int age = sc.nextInt();

		System.out.println("Enter Name:");
		sc.nextLine();
		String nm = sc.next();

		System.out.println("Enter a Gender");
		char gender = sc.next().charAt(0);// method chaining

		
		System.out.println(method1());
		System.out.println(method2());
		System.out.println(getGender(gender));
		System.out.println(showName(nm));
		System.out.println(getAge(age));
		

	}

}
