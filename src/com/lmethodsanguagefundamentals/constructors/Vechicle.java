package com.lmethodsanguagefundamentals.constructors;

public class Vechicle {

	String model;
	String brand;

	Vechicle() {
		System.out.println("Vechicle no arg constructor called");
	}

	Vechicle(String model, String brand) {
		super();
		System.out.println("Vechicle class ");
		this.model = model;
		this.brand = brand;
	}

	public static void main(String[] args) {
		System.out.println("Vechicle class main method started");

	}

}

 class Car0 extends Vechicle {
	
	public static void main(String[] args) {
		System.out.println("Car class main method started");
		Car0 c=new Car0();
		System.out.println("Car class main method ended");
	}
}