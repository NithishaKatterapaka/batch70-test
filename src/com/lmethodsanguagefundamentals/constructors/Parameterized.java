package com.lmethodsanguagefundamentals.constructors;

public class Parameterized {

	String id;
	String name;
	int age;

	Parameterized() {
		System.out.println("NO arg constructor called");
	}

	Parameterized(String id, String name, int age) {
		this.id = id;
		this.name = name;
		this.age = age;
		System.out.println("Parameterized callled");
	}

	public static void main(String[] args) {
		System.out.println("Main method Started");

		Parameterized p = new Parameterized("jfs-002", "Tilak", 22);
		p.show();

		Parameterized p1 = new Parameterized("jfs-001", "Samson", 30);
		p1.show();

		System.out.println("main method Ended");

	}

	void show() {
		System.out.println(id);
		System.out.println(name);
		System.out.println(age);
	}
}
