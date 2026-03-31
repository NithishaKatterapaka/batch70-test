package com.lmethodsanguagefundamentals.constructors;

public class Car {
	String model;
	String brandname;
	double price;
	String color;
	
	Car(String cname,String brandname,double price,String color){
		this.model=model;
		this.brandname=brandname;
		this.price=price;
		this.color=color;
		System.out.println(" ");
		}

	public static void main(String[] args) {
		System.out.println("Car Details :");
		
		Car c=new Car("Sonet","KIA",1000000.0,"Blue");
		c.display();
		
		Car c1= new Car("Thaar","Hyondoi",1500000,"Black");
		c1.display();
	}
	void display() {
    System.out.println("Car Name :"+model);
    System.out.println("Car Brand Name:"+brandname);
    System.out.println("Car price:"+price);
    System.out.println("Car Color:"+color);
}
}
