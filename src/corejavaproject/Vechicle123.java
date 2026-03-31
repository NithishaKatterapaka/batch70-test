package corejavaproject;

 class Vechicle12{
	
	String brand;

	Vechicle12(String brand) {
		this.brand = brand;
	}

	void start() {
		System.out.println("Vechicle Created");
System.out.println("Brand name:"+brand);
	}
}

	class Car23 extends Vechicle12{
		
	String model;
	double price;

	Car23(String model,double price){
		super("Mahindra");
		super.start();
		this.model =model;
		this.price=price;
	}

	void start() {
		System.out.println("Car Started");
		System.out.println("model name:"+model);
		System.out.println("price name:"+price);
		System.out.println("*************************");
	}

}

public class Vechicle123 {

	public static void main(String[] args) {
		System.out.println("main method started");
		
		
		Car23 c=new Car23("mahindra",10000000.0);
		c.start();
		
		
	    Car23 c1=new Car23("Maruthi",200000.0);
	   c1.start();
	    
	    Car23 c2=new Car23("Kia",12000000.0);
	    c2.start();
			
		}
	

	}

