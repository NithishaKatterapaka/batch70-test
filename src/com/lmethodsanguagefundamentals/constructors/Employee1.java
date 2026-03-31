package com.lmethodsanguagefundamentals.constructors;

public class Employee1 {
	String eid;
	String name;
	double salary;

	Employee1() {
		System.out.println("no-arg constructor called");
		eid = "JFS-101";
		name = "unknown";
		salary = 50000.0;
	}

	Employee1(String eid, String name, double salary) {
		this.eid = eid;
		this.name = name;
		this.salary = salary;
		
		System.out.println(" ");
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		Employee1 e1 = new Employee1();
		e1.display();

		Employee1 e2 = new Employee1("JFS-102", "Sanju", 60000.0);
		e2.display();
	}

	void display() {
		System.out.println("Employee Id         :" + eid);
		System.out.println("Employee Name       :" + name);
		System.out.println("Employee Salary     :" + salary);

	}
}