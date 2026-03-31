package corejavaproject;

import java.util.Scanner;

public class OnlineFoodOrdering {

	static double calculateItemTotal(double price, int quantity) {

		return price * quantity;

	}

	static double addGST(double amount) {
		double gst = amount * 0.05;
		return  gst;
	}

	static double adddeliveryCharges(double amount) {
		return amount = 40;

	}

	static void printBill(double finalAmount) {
		System.out.println("Total Amount:" + finalAmount);
	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Price:");
		double price = sc.nextDouble();

		System.out.println("Enter Quality:");
		int quality = sc.nextInt();

		double itemTotal = calculateItemTotal(price, quality);
		double afterGST = addGST(itemTotal);
		System.out.println("GST:"+afterGST);

		double delCharge = adddeliveryCharges(afterGST);
		
		double finalAmount=itemTotal+afterGST+delCharge;
		System.out.println("Delivery charges:"+delCharge);

		printBill(finalAmount);
		sc.close();

	}

}
