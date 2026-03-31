package com.javaintro;

public class Student {

//	instance variables
	int sid;
	String sname;

//	static variables
	static int collegeId;
	static String collegeName;

	public static void main(String[] args) {
		System.out.println("main method started!!");
		System.out.println("Vcube Information!!");

//		initializing & accessing the static data directly.

		collegeId = 222;
		collegeName = "Vcube";

		System.out.println("College ID : " + collegeId);// 0
		System.out.println("College Name : " + collegeName);// null

//		initializing & accessing the instance data 
//		Note : we cannot access instance data in static area.
//		If we want to access instance data in static area, we must need to create object.

		System.out.println("***Object1 Info***");

		Student s1 = new Student();

		s1.sid = 18;
		s1.sname = "Virat kohli";
		System.out.println("College ID : " + collegeId);// 0
		System.out.println("College Name : " + collegeName);// null
		System.out.println("Student ID : " + s1.sid);
		System.out.println("Student Name : " + s1.sname);

		System.out.println("***Object2 Info***");

		Student s2 = new Student();
		s2.sid = 7;
		s2.sname = "Dhoni";
		System.out.println("College ID : " + collegeId);// 0
		System.out.println("College Name : " + collegeName);// null
		System.out.println("Student ID : " + s2.sid);
		System.out.println("Student Name : " + s2.sname);

		System.out.println("***Object3 Info***");

		collegeId = 444;
		collegeName = "V cube";

		Student s3 = new Student();
		s3.sid = 1;
		s3.sname = "Klrahul";
		System.out.println("College ID : " + collegeId);// 0
		System.out.println("College Name : " + collegeName);// null
		System.out.println("Student ID : " + s3.sid);
		System.out.println("Student Name : " + s3.sname);

		System.out.println("****object4 Info****");
		Student s4 = new Student();
		s4.sid = 33;
		s4.sname = "Hardik";
		System.out.println("College ID : " + collegeId);// 0
		System.out.println("College Name : " + collegeName);// null
		System.out.println("Student ID : " + s4.sid);
		System.out.println("Student Name : " + s4.sname);

		System.out.println("****object5 Info****");

		Student s5 = new Student();
		s5.sid = 15;
		s5.sname = "Bhuvi";
		System.out.println("College ID : " + collegeId);// 0
		System.out.println("College Name : " + collegeName);// null
		System.out.println("Student ID : " + s5.sid);
		System.out.println("Student Name : " + s5.sname);

	}

}
