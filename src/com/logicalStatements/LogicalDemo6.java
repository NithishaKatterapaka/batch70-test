package com.logicalStatements;

import java.util.Scanner;

public class LogicalDemo6 {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Your Age   :");
		int age = sc.nextInt();
		System.out.println("Are you have an Account..?");
		boolean hasbankAccount = sc.nextBoolean();

		if (age > 10) {
			if (hasbankAccount) {
				System.out.println("Are you a SBI bank holder..?");
				boolean areYouSBIBankHolder = sc.nextBoolean();
				if (areYouSBIBankHolder) {
					System.out.println("You can Deposite amount in your account");
				} else {
					System.out.println("Sorry you must need to create a account in the SBI bank!!");
				}
			} else {
				System.out.println("You must need to take an Account!!");
			}
		} else {
			System.out.println("Your age  is Okay but you can not able to handle savings Account you should take joint account with your parents!!");
		}
		sc.close();
	}
}