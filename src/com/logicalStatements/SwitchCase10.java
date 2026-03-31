package com.logicalStatements;

import java.util.Scanner;

public class SwitchCase10 {

	public static void main(String[] args) {
		System.out.println("Welcome To Vcube Vegitable Market");
		Scanner sc = new Scanner(System.in);

		String yn;
		double totalBill = 0;

		do {
			System.out.println("\nEnter Category :");
			String cate = sc.next().toLowerCase();

			double price = 0;
			switch (cate) {

			case "veg": {

				System.out.println("Enter a item for Vegitable  :");
				String item = sc.next().toLowerCase();

				switch (item) {
				case "tmt" -> {
					System.out.println("Tomato - 30/kg");
					price = 30;
				}
				case "ptt" -> {
					System.out.println("Potato - 40/kg");
					price = 40;
				}
				case "dms" -> {
					System.out.println("Drumsticks - 80/kg");
					price = 80;
				}
				case "car" -> {
					System.out.println("Carrot - 50/kg");
					price = 50;
				}
				case "oni" -> {
					System.out.println("Onion - 35/kg");
					price = 35;
				}
				case "brn" -> {
					System.out.println("Brinjal - 45/kg");
					price = 45;
				}
				case "cab" -> {
					System.out.println("Cabbage - 25/kg");
					price = 25;
				}
				case "pea" -> {
					System.out.println("Peas - 60/kg");
					price = 60;
				}
				case "bee" -> {
					System.out.println("Beetroot - 40/kg");
					price = 40;
				}
				case "gar" -> {
					System.out.println("Garlic - 120/kg");
					price = 120;
				}
				default -> System.out.println("Item not available");
				}
				break;
			}

			case "fru": {

				System.out.println("Enter a item for Fruit  :");
				String item = sc.next().toLowerCase();

				switch (item) {
				case "mng" -> {
					System.out.println("Mango - 300/kg");
					price = 300;
				}
				case "orng" -> {
					System.out.println("Orange - 100/kg");
					price = 100;
				}
				case "bna" -> {
					System.out.println("Banana - 50/kg");
					price = 50;
				}
				case "apl" -> {
					System.out.println("Apple - 120/kg");
					price = 120;
				}
				case "grp" -> {
					System.out.println("Grapes - 90/kg");
					price = 90;
				}
				case "pap" -> {
					System.out.println("Papaya - 60/kg");
					price = 60;
				}
				case "pin" -> {
					System.out.println("Pineapple - 70 each");
					price = 70;
				}
				case "wtm" -> {
					System.out.println("Watermelon - 40/kg");
					price = 40;
				}
				case "str" -> {
					System.out.println("Strawberry - 150/box");
					price = 150;
				}
				default -> System.out.println("Item not available");

				}
				break;
			}
			default:
				System.out.println("Invalid Category");

			}

			if (price > 0)

			{
				System.out.println("enter quantity:");
				int qty = sc.nextInt();

				double amount = price * qty;
				double gst = amount * 0.05;
				double total = amount + gst;

				totalBill += total;
				System.out.println("Item Price: " + price);
				System.out.println("Quantity: " + qty);
				System.out.println("Amount: " + amount);
				System.out.println("GST (5%): " + gst);
				System.out.println("Total: " + total);
				System.out.println("Total Bill Amount: " + totalBill);

			}
			System.out.println("Click on Y or N");
			yn = sc.next();

		} while (yn.equalsIgnoreCase("y"));

		System.out.println("Total Bill Amount: " + totalBill);
		System.out.println("Thank You Visit Again!");

		sc.close();
	}
}
