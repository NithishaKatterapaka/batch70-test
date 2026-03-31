package com.logicalStatements;

import java.util.Scanner;

public class NestedIf {

	public static void main(String[] args) {
		System.out.println("Welcome V cube Matrimonial Website!!");
		Scanner sc = new Scanner(System.in);

		System.out.println("Tell me about your name :");
		String name = sc.nextLine();
		System.out.println("Hello Mr" + name);
		System.out.println("Can you tell me how much Assests you have..?");
		double assests = sc.nextDouble();
		System.out.println("Enter your Salary Info:");
		double salary = sc.nextDouble();
		if (assests >= 50000000.00 && salary >= 250000.00) {
			System.out.println("Yes!! Then we can start the conversation");
			System.out.println("Enter your age:");
			int age = sc.nextInt();
			if (age >= 28 &&age >= 26) {
				System.out.println("Oh okay!! Shall we proceed further");
				System.out.println("Can your weight..?");
				double weight = sc.nextDouble();
				if (weight <= 70 && weight >= 65) {
					System.out.println("kay cool!!Lets Enter your Height :");
					float height = sc.nextFloat();
					if (height >= 5.4 && height <= 6.2) {
						System.out.println("Okay  Good to go!!");
						System.out.println("Do you have Siblings..?");
						boolean sibStatus = sc.nextBoolean();
						if (!sibStatus) {
							System.out.println("Okay!! We will get back to you soon");
						} else {
							System.out.println("OMG!!!!!!!");
						}
					} else {
						System.out.println("You height is Too long or too short!! not matching");
					}
				} else {
					System.out.println("You must Join in GYm!!");
				}
			} else {
				System.out.println("Sorry!! Your age is not matching with your profile !");
			}
		} else {
			System.out.println("Soryy !!All the best");
		}
       sc.close();
	}

}
