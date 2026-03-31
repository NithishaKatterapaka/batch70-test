package com.lmethodsanguagefundamentals.constructors;

public class Mobile1 {
	class Mobile2 {
		String brand;

		Mobile2(String brand) {

			this.brand = brand;
		}
	}

	class Mobile3 extends Mobile2 {
		String name;
		String model;

		Mobile3(String name, String model) {
			super("realmi");

			this.name = name;
			this.model = model;
		}
	}

	class Mobile4 extends Mobile3 {
		String color;
		double price;

		Mobile4(String color, double price) {
			super("Phone", "pro9");
			this.color = color;
			this.price = price;
		}
	}

	class Mobile5 extends Mobile4 {
		String ram;

		Mobile5(String ram) {
			super("blue", 15000);
			this.ram = ram;

		}

		void display() {
			System.out.println("Brand      :" + brand);
			System.out.println("name       :" + name);
			System.out.println("Model      :" + model);
			System.out.println("Color      :" + color);
			System.out.println("Price      :" + price);
		}
	}

	public static void main(String[] args) {
		Mobile1 m = new Mobile1();
		Mobile5 m5 = m.new Mobile5("128GB");
		m5.display();

	}

}
