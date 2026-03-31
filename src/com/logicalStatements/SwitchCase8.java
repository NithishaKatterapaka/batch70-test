package com.logicalStatements;

import java.util.Scanner;

public class SwitchCase8 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter day :");
		String day = sc.next();

		String days = switch ("day") {

		case "Monday" -> {
			yield "Lazy day";
		}
		case "Tuesday", "Wednesday", "Thursday" -> {
			yield "Normal Days";
		}
		case "Friday" -> {
			yield "Weekend Mood On";
		}
		case "Saturday", "Sunday" -> {
			yield " Weekend Holidays";
		}
		default ->{
			yield "Invalid details";
		}
		};
		System.out.println(days);

		sc.close();
	}
}
