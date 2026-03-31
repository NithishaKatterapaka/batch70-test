package com.lmethodsanguagefundamentals.constructors;

public class Cricketer {

	int jno;
	String name;
	int age;


	Cricketer() {

		System.out.println("Cricketer Details");
	}

	public static void main(String[] args) {

		System.out.println("Main Method Started");
		Cricketer c = new Cricketer();
		c.jno = 1;
		c.name = "KL Rahul";
		c.age = 32;
		c.show();
//		System.out.println(c.jno);
//		System.out.println(c.name);
//		System.out.println(c.age);

		Cricketer c2 = new Cricketer();
		c2.jno = 7;
		c2.name = "MS Dhoni";
		c2.age = 40;
		c2.show();
//		System.out.println(c2.jno);
//		System.out.println(c2.name);
//		System.out.println(c2.age);
	}

	void show() {
		System.out.println(jno);
		System.out.println(name);
		System.out.println(age);
	}
	
	}

