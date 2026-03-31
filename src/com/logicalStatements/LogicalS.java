package com.logicalStatements;

import java.util.Scanner;

public class LogicalS {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc= new Scanner(System.in);
		
		System.out.println("Enter yor age:");
		int age=sc.nextInt();
		
		if(age>18) {
			System.out.println("Your eligible for Voting and Driving!!");
			}
		else {
			System.out.println("your not eligible for Voting and Driving");
		}
		System.out.println("main method ended");
		sc.close();
	}

}
