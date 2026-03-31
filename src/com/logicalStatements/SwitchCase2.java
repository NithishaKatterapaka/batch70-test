package com.logicalStatements;

import java.util.Scanner;

public class SwitchCase2 {

	public static void main(String[] args) {
		System.out.println("Enter Shoes number to provide the details");
		Scanner sc = new Scanner(System.in);
		int no = sc.nextInt();
		switch (no) {
		case 12 -> System.out.println("This is the last size");
		case 10 -> System.out.println("This is the large size");
		case 8 -> System.out.println("This is the medium size");
		case 6 -> System.out.println("This is the small size");
		case 4 -> System.out.println("This is the extra small size");
		}

	}

}
