package com.lmethodsanguagefundamentals;

import java.util.Scanner;

public class Details {

	public static void main(String[] args) {
		Details d = new Details();
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter your Name is:");
		String fn = sc.next();

		System.out.println("Enter your Last Name is :");
		String ln = sc.next();
		d.getEmployeeName(fn, ln);

		System.out.println("Enter Your Age :");
		int age = sc.nextInt();
		d.getEmployeeAge(age);

		System.out.println("Enter your Father Name :");
		String fr = sc.next();
		d.getEmployeeFname(fr);

		System.out.println("Enter Your mother Name :");
		String mn = sc.next();
		d.getEmployeeMname(mn);

		System.out.println("Enter your Sister Name :");
		String sn = sc.next();
		d.getEmployeeSname(sn);

		System.out.println("Enter Your Gender:");
		char c = sc.next().charAt(0);
		d.getEmployeeGender(c);

		System.out.println("Enter your salar:");
		double sal = sc.nextDouble();
		d.getEmployeeSalary(sal);

		System.out.println("Enter Your bonus:");
		double bon = sc.nextDouble();
		d.getEmployeeBonus(bon);

		System.out.println("enter your Height:");
		double h = sc.nextDouble();
		d.getEmployeeHeight(h);

		System.out.println("Enter your Weight:");
		double w = sc.nextDouble();
		d.getEmployeeHeight(w);

		System.out.println("Enter your Mobile number:");
		String p = sc.next();
		d.getEmployeeMnumber(p);

		System.out.println("Enter your marks:");
		byte mb = sc.nextByte();
		d.getEmployeemarks(mb);

		System.out.println("Enter your Percentage:");
		float mp = sc.nextFloat();
		d.getEmployeemPercentage(mp);

		System.out.println("Enter Your Rank:");
		short s = sc.nextShort();
		d.getEmployeeRank(s);

		System.out.println("Enter your Birth Date:");
		String bd = sc.next();
		d.getEmployeeBdate(bd);

		System.out.println("Enter your Blood Group:");
		char bg = sc.next().charAt(0);
		d.getEmployeeBgroup(bg);

		System.out.println("Enter Your Village Name:");
		String vn = sc.next();
		d.getEmployeeVname(vn);

		System.out.println("Enter Your Mandal Name:");
		String mnn = sc.next();
		d.getEmployeeMname(mnn);

		System.out.println("Enter Your Distic Name:");
		String dn = sc.next();
		d.getEmployeeDname(dn);

		System.out.println("Enter Your Favourate God:");
		String fg = sc.next();
		d.getEmployeeFgod(fg);
		
		System.out.println("Enter Your School NAme :");
		String scn=sc.next();
		d.getEmployeeSChoolname(scn);

		System.out.println("Enter Your Favourate Colour:");
		String fc = sc.next();
		d.getEmployeeFcolour(fc);

		System.out.println("Enter Your Favourate place:");
		String pc = sc.next();
		d.getEmployeeFplace(pc);

		System.out.println("Enter Your Favourate Hero:");
		String fh = sc.next();
		d.getEmployeeFhero(fh);

		System.out.println("Enter Your Favourate Heroien:");
		String fhr = sc.next();
		d.getEmployeeFheroien(fhr);

		System.out.println("Enter Your Favourate Food :");
		String ff = sc.next();
		d.getEmployeeFfood(ff);

		System.out.println("Enter Your Favourate Chocolate:");
		String fch = sc.next();
		d.getEmployeeFchocolate(fch);

		System.out.println("Enter Your Favourate Ice Cream Flavour:");
		String fif = sc.next();
		d.getEmployeefIf(fif);

		System.out.println("Enter Your Long Term Goal :");
		String gl = sc.next();
		d.getEmployeeLGoal(gl);

		System.out.println("Enter Your Short Term Goal :");
		String sgl = sc.next();
		d.getEmployeeSGoal(sgl);
	}

	void getEmployeeName(String fn, String ln) {
		System.out.println("The Employee Full Name is :" + fn + " " + ln);

	}

	void getEmployeeFname(String fr) {
		System.out.println("Father Name of Employee is:" + fr);
	}

	void getEmployeeMname(String mn) {
		System.out.println(" Mother Name of Employee is:" + mn);
	}

	void getEmployeeAge(int age) {
		System.out.println("The Age Of Employeee is:" + age);

	}

	void getEmployeeGender(char c) {
		System.out.println("Gender of Employee:" + c);
	}

	void getEmployeeSalary(double sal) {
		System.out.println(" Salary of Employee :" + sal);
	}

	void getEmployeeBonus(double bon) {
		System.out.println("Bonus of Employee :" + bon);
	}

	void getEmployeeSname(String sn) {
		System.out.println("Sister Name of Employee :" + sn);
	}

	void getEmployeeHeight(double h) {
		System.out.println("Height of Employee:" + h);
	}

	void getEmployeeWeight(double p) {
		System.out.println("Height of Employee:" + p);
	}

	void getEmployeeMnumber(String m) {
		System.out.println("Mobile Number of Employee:" + m);
	}

	void getEmployeemarks(byte mb) {
		System.out.println("Marks of Employee :" + mb);
	}

	void getEmployeemPercentage(float mp) {
		System.out.println("percentage of Employee:" + mp);
	}

	void getEmployeeRank(short s) {
		System.out.println("Employee Rank:" + s);
	}

	void getEmployeeBdate(String bd) {
		System.out.println("Employee Birth Date :" + bd);
	}

	void getEmployeeBgroup(char bg) {
		System.out.println("Employee Blood Group:" + bg);
	}

	void getEmployeeVname(String vn) {
		System.out.println("Employee Village Name:" + vn);
	}

	void getemployeeMname(String mnn) {
		System.out.println("Employee Mondal Name" + mnn);
	}

	void getEmployeeDname(String dn) {
		System.out.println("Employee Distic Name:" + dn);
	}

	void getEmployeeSChoolname(String scn) {
		System.out.println("Employee School Name:" + scn);
	}

	void getEmployeeFgod(String fg) {
		System.out.println("Favourate God Of Employee:" + fg);
	}

	void getEmployeeFcolour(String fc) {
		System.out.println("Employee Favorate Colour:" + fc);
	}

	void getEmployeeFplace(String fp) {
		System.out.println("Favourate Place Of Employee:" + fp);
	}

	void getEmployeeFhero(String fh) {
		System.out.println("Favourate Hero of Employee:" + fh);
	}

	void getEmployeeFheroien(String fhr) {
		System.out.println("Favourate Heroien of Employee:" + fhr);
	}

	void getEmployeeFfood(String ff) {
		System.out.println("Favourate Food Of Employee:" + ff);
	}

	void getEmployeeFchocolate(String fch) {
		System.out.println("Employee Favourate Chocolate :" + fch);
	}

	void getEmployeefIf(String fif) {
		System.out.println("Employee Favourate IceCreame Flavour:" + fif);
	}

	void getEmployeeLGoal(String gl) {
		System.out.println("Employee Long Term Goal is :" + gl);
	}

	void getEmployeeSGoal(String sgl) {
		System.out.println("Employee Short Term Goal is:" + sgl);
	}

}
