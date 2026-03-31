package com.lmethodsanguagefundamentals.constructors;

public class Student1 {

	String name;
	int age;
	String course;

	Student1() {
		this("name");
		System.out.println("No arg constructor called");
	}

	Student1(String name) {
		this(name, 15);
		System.out.println("One Arg Constructor called");
	}

	Student1(String name, int age) {
		this(name, age, "course");

		System.out.println("Two arg Constructor called");
	}

	Student1(String name, int age, String course) {
		System.out.println("Three arg constructor Called");
		this.name="Srinithya";
		this.age=15;
		this.course="CSC";
		System.out.println("**************");
	}
	

	public static void main(String[] args) {

		System.out.println("Main method started");
		Student1 s1 = new Student1();
		s1.studentInfo();
	}

	void studentInfo() {
		System.out.println("Student Name is     :" + name);
		System.out.println("Student Age is       :" + age);
		System.out.println("Student Course name  :" + course);
	}
}
