package com.lmethodsanguagefundamentals.constructors;

public class Car1 {
	String brand;
	String model;
	int year;
	double price;
	String color;
	
	Car1(){
		this("brand");
		System.out.println("No arg Constructor called");
	}
	
	Car1(String brand){
		this(brand,"model");
		System.out.println(" One arg Constructor called");
		
	}
	Car1(String brand ,String model){
		this(brand,model,2025);
		System.out.println("Two arg Constructor called");
	}

	
	Car1(String brand ,String model,int year){
		this(brand,model,year,1000000);
		System.out.println("Three arg Constructor called");
		
	}
	Car1(String brand ,String model,int year,double price){
		this(brand,model,year,price,"color");
		System.out.println("Four arg Constructor called");
	}
	
	Car1(String brand ,String model,int year,double price,String color){
		System.out.println("Fifth arg Constructor called");
		this.brand="Maruthi Suzukhi";
		this.model="Express";
		this.year=2025;
		this.price=1000000;
		this.color="Black";
	}
	
	public static void main(String[] args) {
		Car1 c= new Car1();
		System.out.println("Brand is           :"+c.brand);
		System.out.println("model is           :"+c.model);
		System.out.println("Launched in        :"+c.year);
		System.out.println("Price is           :"+c.price);
		System.out.println("Color is           :"+c.color);

	}

}
