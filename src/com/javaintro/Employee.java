package com.javaintro;

public class Employee {
	int eid;
	String ename;
	int esalary;
	double bonus;

	public static void main(String[] args) {
		Employee e = new Employee();
		e.eid=12;
		e.ename="Rishi";
		e.bonus();
	}

	public void bonus () {
		int esalary = 20000;
	     bonus = 20000*20/100;
		System.out.println("EmployeeId :" +eid);
      	System.out.println("EmployeeName :" +ename);
      	System.out.println("EmployeeSalary :" +esalary);
      	System.out.println("Employeebonus:" +(bonus));
      	System.out.println("total salary:" +(esalary+bonus));

}
}
