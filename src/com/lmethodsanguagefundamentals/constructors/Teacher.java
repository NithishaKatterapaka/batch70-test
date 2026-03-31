package com.lmethodsanguagefundamentals.constructors;

import java.util.Scanner;

public class Teacher {
	String tname;
	int tid;
	int tage;
	double salary;
	String tsubject;
	
	Teacher(){
		System.out.println("Teacher Details");
	}
	
     void display() {
		System.out.println(tname);
		System.out.println(tid);
		System.out.println(tage);
		System.out.println(salary);
		System.out.println(tsubject);
	}
	
	

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		Teacher t= new Teacher();
		
		System.out.println("Enter name:");
		t.tname=sc.next();
		
		System.out.println("Enter Id:");
		t.tid=sc.nextInt();
		
		System.out.println("Enter Age:");
		t.tage=sc.nextInt();
		
		
		System.out.println("Enter Salary:"); 
		t. salary=sc.nextDouble();
		
		System.out.println("Enter Subject:");
		t.tsubject=sc.next();
		
		System.out.println("******Teacher Information*****");
		t.display();
	}

}
