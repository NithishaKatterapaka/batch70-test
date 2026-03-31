package com.mocktest;

public class EmployeeCounter {

	 int emp=0;
	 static{
	

		System.out.println("Company started");
		int emp=0;
	}

	static void getTotalemployees() {
		System.out.println("Total Employees are ");
       
	}

	public static void main(String[] args) {
		
		EmployeeCounter c = new EmployeeCounter();
		EmployeeCounter c1 = new EmployeeCounter();
		EmployeeCounter c2 = new EmployeeCounter();
		EmployeeCounter c3 = new EmployeeCounter();
		EmployeeCounter.getTotalemployees();

	}

	{
		System.out.println("New Employee joing");
		displayEmployeeNumber();
		emp=emp+1;

	}

	void displayEmployeeNumber() {
		System.out.println("This is employee number:" + emp);

	}
}
