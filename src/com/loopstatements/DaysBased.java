package com.loopstatements;

import java.util.Scanner;

public class DaysBased {

	static void displayDays(int day) {

		String result = switch (day) {

		case 1 -> {
			yield "Monday";
		}
		case 2 -> {
			yield "Tuesday";
		}
		case 3 -> {
			yield "Wednesday";
		}
		case 4 -> {
			yield "Thursday";
		}
		case 5 -> {
			yield "Friday";
		}
		case 6 -> {
			yield "Saturday";
		}
		case 7 -> {
			yield "Sunday";
		}
		default -> {
			yield "Invalid";
		}
		};

		System.out.println(result);
	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a number :");
		int day = sc.nextInt();

		displayDays(day);
	}
}