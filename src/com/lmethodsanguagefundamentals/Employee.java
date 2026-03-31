package com.lmethodsanguagefundamentals;

public class Employee {
	String name = "Srikanth";

	public static void main(String[] args) {
		Employee e1= new Employee();
		getEmployee(e1);
	}
 
	static void getEmployee(Employee e1) {
		System.out.println(e1.name);
	}
}
