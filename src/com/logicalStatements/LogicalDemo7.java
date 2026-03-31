package com.logicalStatements;

import java.util.Scanner;

public class LogicalDemo7 {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your marks :");
		int marks=sc.nextInt();
		if(100<marks ||100<=marks) {
			System.out.println("Invalid Marks");
		}else if(80<marks) {
			System.out.println("Grade A");
		}else if(60<marks) {
			System.out.println("Grade B");
			
		}else if(50<marks) {
			System.out.println("Grade C");

		}else if(30<marks) {
			System.out.println("Just Passed");
		}else {
			System.out.println("Failed");
		}
		sc.close();
	}

}
