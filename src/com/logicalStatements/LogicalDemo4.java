package com.logicalStatements;

import java.util.Scanner;

public class LogicalDemo4 {

	public static void main(String[] args) {
		System.out.println("main method started");

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter your marks percentage  :");
		double marksP = sc.nextInt();
		if (marksP > 100 || marksP < 35) {
			System.out.println(" Invalid Marks Percentage!!");
		}
//		else if (marksP >= 35) {
//			System.out.println(" Just Passed");
//		} else if (marksP >= 60) {
//			System.out.println("Grade D");
//		} else if (marksP >= 70) {
//			System.out.println("Grade c");
//		} else if (marksP >= 80) {
//			System.out.println("Grade B");
//		}else if(marksP>=90) {
//			System.out.println(" Grade A");
//		}else {
//			System.out.println(" Failed");
//		}
		else if (marksP >= 90) {
			System.out.println(" Grade A");
		} else if (marksP >= 80) {
			System.out.println("Grade B");
		} else if (marksP >= 70) {
			System.out.println("Grade c");
		} else if (marksP >= 60) {
			System.out.println("Grade D");
		} else if (marksP >= 35) {
			System.out.println(" Just Passed");
		} else {
			System.out.println(" Failed");
		}
        sc.close();
	}
}
