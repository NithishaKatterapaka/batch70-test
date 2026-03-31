package com.logicalStatements;

import java.util.Scanner;

public class LogicalDemo5 {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your age :");
		int age = sc.nextInt();

		System.out.println("Do you have License....?");
		boolean hasLicense = sc.nextBoolean();
		if (age > 18) {
			if (hasLicense) {
				System.out.println("Are you Indian..?");
				boolean areYouIndian = sc.nextBoolean();
				if (areYouIndian) {
					System.out.println("You are eligible for Driving !! ");
				} else {
					System.out.println("your age & License is good to go but you dont have a Citizinship!!");
				}
			} else {
				System.out.println("Your age is okay to proceed but you must need to provide the Licence!!");
			}
		} else {
			System.out.println("You are not eligible for Driving ");
		}
		sc.close();
	}

}
