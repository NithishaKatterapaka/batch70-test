package com.lmethodsanguagefundamentals.constructors;

public class Laptop {
	String brand;
	String processor;
	String ram;
	double price;
	
	Laptop(){
		this("brand");
		System.out.println("No arg constructor called");
	}

	Laptop(String brand){
		this(brand,"processor");
		System.out.println("One arg constructor called");
	}
	
	Laptop(String brand ,String processor){
		this(brand,processor,"ram");
		System.out.println("Two arg costructor called");
	}
	
	Laptop(String brand,String processor,String ram){
		this(brand,processor,ram,55000);
		System.out.println("Three Arg constructor called");
	}
	
	Laptop(String brand,String processor,String ram,double price){
		System.out.println("Four arg Constructor called");
		
		this.brand="Lenovo";
		this.processor="intel core";
		this.ram="800GB";
		this.price=55000;
	}
				
	public static void main(String[] args) {
		System.out.println("Main method started");
		Laptop l= new Laptop();
		System.out.println("Laptop brand            :"+l.brand);
		System.out.println("Laptop processor        :"+l.processor);
		System.out.println("Laptop ram              :"+l.ram);
		System.out.println("Laptop price            :"+l.price);
		

	}

}
