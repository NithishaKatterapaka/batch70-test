package caseStudy;

import java.util.Scanner;

 class Employee {
	int eid;
	String ename;
	int eage;
	String emobileNo;
	double basic;
	int hra;
	double da;
	double grossSalary;
	double netSalary;

	Employee() {
		this.eid = 1;
		this.ename = "Unknown";
		this.eage = 26;
		this.emobileNo = "1234589760";
		this.basic = 30000;
		this.hra = 5000;
		this.da = 2000;

	}

	Employee(int eid, String ename, int eage, String emobileNo, double basic, int hra, double da) {

		this.eid = eid;
		this.ename = ename;
		this.eage = eage;
		this.emobileNo = emobileNo;
		this.basic = basic;
		this.hra = hra;
		this.da = da;

	}

	void salCalculation() {
		this. grossSalary = basic + hra + da;
		double pf = basic * 0.10;
		double tax = grossSalary * 0.05;
		this. netSalary = grossSalary - (pf + tax);

	}

	void displayCategory() {
		if (netSalary > 50000) {
			System.out.println("Category :High");

		} else if (netSalary > 30000) {
			System.out.println("Category :Medium");
		} else {
			System.out.println("Category :Low");
		}
	}

	void display() {
		System.out.println(" Id             :" + eid);
		System.out.println(" Name           :" + ename);
		System.out.println(" Age            :" + eage);
		System.out.println(" Mobile Number  :" + emobileNo);
		System.out.println(" Basic Salary   :" + basic);
		System.out.println(" HRA            :" + hra);
		System.out.println(" Da             :" + da);
		System.out.println(" Gross Salary   :" + grossSalary);
		System.out.println(" Net Salary     :" + netSalary);
	}
 }
	public class EmployeeDetails {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Employee e = new Employee();
		e.salCalculation();
		e.display();
		e.displayCategory();

		System.out.println("");

		System.out.println("Enter your Id           :");
		int id = sc.nextInt();
		System.out.println("Enter Your name         :");
		String name = sc.next();
		System.out.println("Enter your Age          :");
		int age = sc.nextInt();
		System.out.println("Enter Your Mobile number :");
		String mobileNo = sc.next();
		System.out.println("Enter your basic Salary  :");
		double basic = sc.nextDouble();
		System.out.println("Enter Your HRA           :");
		int hra = sc.nextInt();
		System.out.println("Enter Your DA            :");
		double da = sc.nextDouble();
		System.out.println("");
		Employee e1 = new Employee(id, name, age, mobileNo, basic, hra, da);
		e1.salCalculation();
		System.out.println("Employee Details:");

		e1.display();
		e1.displayCategory();
//		System.out.println("");

	}
}
