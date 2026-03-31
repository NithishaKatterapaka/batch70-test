package com.lmethodsanguagefundamentals.constructors;

public class Student {

	String name;
	int age;
	int marks;

	Student(String name, int age, int marks) {
		this.name = name;
		this.age = age;
		this.marks = marks;
		
		System.out.println("^^^^^^^^^^^^^^^^^");

	}

	public static void main(String[] args) {
		Student s = new Student("Nithya", 22, 95);
		s.show();

		Student s1 = new Student("Ram", 25, 96);
		s1.show();
		
		Student s2 = new Student("Krishna", 23, 97);
		s2.show();
		
		Student s3 = new Student("Rishi", 22, 96);
		s3.show();

	}

	void show() {
		System.out.println(name);
		System.out.println(age);
		System.out.println(marks);

	}
}
