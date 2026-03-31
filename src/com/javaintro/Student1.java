package com.javaintro;

public class Student1 {
//	primitive+instance variable
	int id;
//	object+instance variable
	String name;
//	primitive+static variable
	static int collegeid = 55;
	// object+static variable
	static String collegename = "Vss";

	public static void main(String[] args) {
		System.out.println("main method started");

//		Creating object for accessing instance data members
		Student1 s1 = new Student1();
		System.out.println(s1.id);
		System.out.println(s1.name);
//		Accessing static data directly
		System.out.println(Student1.collegeid);
		System.out.println(Student1.collegename);
		
		System.out.println(s1.collegeid);
		System.out.println(s1.collegename);
	}

}
