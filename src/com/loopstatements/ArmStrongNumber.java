package com.loopstatements;

import java.util.Scanner;

public class ArmStrongNumber {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a number:");
		int num = sc.nextInt();

		int original = num;
		int sum = 0;
		int count = 0;

		for (int temp = num; temp > 0; temp = temp / 10) {
			count++;
		}

		for (int temp = num; temp > 0; temp = temp / 10) {
			int digit = temp % 10;

			int power = 1;
			for (int i = 1; i <= count; i++) {
				power = power * digit;
			}

			sum = sum + power;
		}

		if (sum == original) {
			System.out.println("Armstrong Number");
		} else {
			System.out.println("Not an Armstrong Number");
		}

		sc.close();
	}
}