package corejavaproject;

public class Car {

	class Vechicle {
		String brand;

		Vechicle(String brand) {

			this.brand = brand;
		}
	}

	class Auto extends Vechicle {
		String name;
		String model;
		double price;

		Auto(String name, String model, double price) {
			super("Suzukhi");

			this.name = name;
			this.model = model;
			this.price = price;
		}
	}

	class ElectricCar extends Auto {
		double capacity;

		ElectricCar(double capacity) {
			super("Maruthi", "Kia", 1000000.0);
			this.capacity = capacity;
		}

		void display() {
			System.out.println("Brand Name    :" + brand);
			System.out.println("Name          :" + name);
			System.out.println("Model         :" + model);
			System.out.println("price         :" + price);
			System.out.println("Capacity      :" + capacity);
		}

	}

	public static void main(String[] args) {

		Car c = new Car();
		ElectricCar e = c.new ElectricCar(70.0);
		e.display();
	}
}