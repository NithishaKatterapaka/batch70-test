package com.lmethodsanguagefundamentals.constructors;

public class Mobile {
	String brand;
	String model;
	double price;
	
	Mobile(){
		this("brand");
		System.out.println("No Arg Constructor called");
	}
	
	Mobile(String brand){
		this(brand,"model");
		System.out.println("One Arg Constructor called");
	}
	
	Mobile(String brand,String model){
		this( brand, model,15000);
		System.out.println("Two arg constructor called");
	}

	Mobile(String brand,String model,double price){
		System.out.println("Three Arg Constructor called");
		this.brand="Samsung";
		this.model="Pro 10 ";
		this.price=price;
	}
	public static void main(String[] args) {
		Mobile m= new Mobile();
		System.out.println("Mobile Brand is      :"+m.brand);
		System.out.println("Mobile Model is      :"+m.model);
		System.out.println("Mobile price is      :"+m.price);

	}

}
