package com.logicalStatements;

import java.util.Scanner;

public class SwitchCase1 {

	public static void main(String[] args) {
		System.out.println("Enter your T-shirt size to provide details");
		Scanner sc = new Scanner(System.in);

		int t_shirtSize = sc.nextInt();
		switch (t_shirtSize) {
		case 36->System.out.println("Small size T-shirt");
//			break;

		case 38->System.out.println("Medium size T-shirt");
//			break;
			
		case 40->System.out.println("Large size T-shirt");
//			break;
			
		case 42->System.out.println("Extra large size T-shirt");
			
			
			default->System.out.println("Entered T-shirt is not added");

		}
	}

}
