package corejavaproject;

public class CarRental {

	String welcome() {
		String name = "Welcome to car rental System";

		return name;
	}

	double perday() {
		double pday = 1000;
		return pday;
	}

	double insurance() {
		double insr = perday() + 500;
		return insr;
	}

	double calculateTotal() {
		double total = insurance() * 2;
		return total;
	}

	public static void main(String[] args) {

		System.out.println("Main method Started");
		CarRental c1 = new CarRental();
		System.out.println(c1.welcome());
		System.out.println(c1.perday());
		System.out.println(c1.insurance());
		System.out.println(c1.calculateTotal());
		// System.out.println("Wel come to car rental system:" +name);
//		c1.perday();
		// System.out.println("Per Day Charge:" +c1.pday);
//		c1.insurance();
		// System.out.println("Insurance :" +c1.insr);
//		c1.calculateTotal();
		// System.out.println("Total Amount:" +c1.total);

	}

}
