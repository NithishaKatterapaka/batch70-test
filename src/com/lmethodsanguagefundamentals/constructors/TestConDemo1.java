package com.lmethodsanguagefundamentals.constructors;

class Animal{
	String name="Puppy";
	void show() {
		System.out.println("Animal"+name);
	}
}
class Dog extends Animal{
	String name="Sweety";
//	note this super can use in instance not static area
	void show() {
		System.out.println("Animal   :"+super.name);
	}
//	cannot us super in a static context
//	cannot us this in a static context
//	static void display(){
//	System.out.println("Animal   :"+this.name);
	}

public class TestConDemo1 {

	public static void main(String[] args) {
		System.out.println("Main method started");
		Dog d= new Dog();
		d.show();
		System.out.println("main method ended");

	}

}
