package com.logicalStatements;

import java.util.Scanner;

public class SwitchCase {
	

	public static void main(String[] args) {
		System.out.println("Cricketer Info:");
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a jersy number to get the details");
		int jno = sc.nextInt();
		switch (jno) {
		case 7:
			System.out.println("Thala for a reason");
			System.out.println("The one & only the best & cool captain Mr.MS Dhoni");
			break;
		case 18:
			System.out.println("The King Kohli");
			System.out.println("The most consistant player in India");
			break;
		case 45:
			System.out.println("The Hitman");
			System.out.println("A good captain & also a good hitter");

		default:
			System.out.println("Entered jersey number details are not added here");

		}

	}

}
