package com.lmethodsanguagefundamentals.constructors;

import java.util.Scanner;

public class Person {
	String name;
	 int age;
	String city;
	String country;

	Person() {
		this("unknown");
		System.out.println("No arg constructor called");
	}

	Person(String name) {
		this(name, 20);
		System.out.println("One arg constructor called");
	}

	Person(String name, int age) {
		this(name, age, "RajannaSircilla");
		System.out.println("Two arg constructor called");
	}

	Person(String name, int age, String city) {
		this(name, age, city, "India");
		System.out.println("Three arg constructor called");
	}

	Person(String name, int age, String city, String country) {
		System.out.println("Four arg constructor called");
		this.name = name;
		this.age = age;
		this.city = city;
	    this.country = country;
	}
	
//	void display() {
//		System.out.println("Name      :"+name);
//		System.out.println("Age       :"+name);
//		System.out.println("City      :"+name);
//		System.out.println("Country   :"+name);
//	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter name           :" );
		String name = sc.next();

		System.out.println("Enter Age            :" );
		int age = sc.nextInt();

		System.out.println("Enter city name      :" );
		String city = sc.next();

		System.out.println("Enter country name   :"  );
		String country = sc.next();
		
		Person p = new Person();
//		p.display();

	}

}
