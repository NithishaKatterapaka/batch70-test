package com.lmethodsanguagefundamentals;

//SRS :Service Requirement Specification
interface In1 {

//	Abstract methods do not specify a body
//	void method1(){
//	
//	}
	public abstract void method2();// abstract method: which does not provide implementation

}

class Student {
	String name;
}

public class MethodDemo7 {

	public static void main(String[] args) {
		System.out.println("MAin method started!!");

//		Student s1=new createStudent()
		Student s1 = new Student();
		s1.name = "Ramesh";
		System.out.println(s1.name);

	}

	Student createStudent() {
		Student s = new Student();
		return s;
	}
}
