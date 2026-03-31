package com.logicalStatements;

import java.util.Scanner;

public class LogicalDemo1 {

	public static void main(String[] args) {
		System.out.println("Main method started");
		Scanner sc= new Scanner(System.in);
		System.out.println("Are you attending class regularly");
		boolean areYouAttendingClassRegularly=sc.nextBoolean();
		if(areYouAttendingClassRegularly) {
			System.out.println("You will understand properly");
		}
		else {
			System.out.println("you are not understand properly");
		}
		boolean areYouAttendingMockInterview=sc.nextBoolean();
		if(areYouAttendingClassRegularly&&areYouAttendingMockInterview) {
			
		}
		sc.close();
	}

}
