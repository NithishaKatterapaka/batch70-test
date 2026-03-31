package com.lmethodsanguagefundamentals.constructors;

class Animal2{
	String name;
	int age;
	public Animal2() {
		System.out.println("Animal no arg constructor called");
	}
	
}
class Monkey extends Animal2{
	public Monkey() {
		super();
		System.out.println("Monkey no arg constructor called");
	}
	
}
public class TestConChDemo2 {

	public static void main(String[] args) {
		System.out.println("main method started");
		Monkey m= new Monkey();
		System.out.println("main method ended");
	}

}
