package com.logicalStatements;

import java.util.Scanner;

public class LogicalDemo2 {

	public static void main(String[] args) {
		System.out.println("Main method started");
		Scanner sc= new Scanner(System.in);
		int a;
		int b;
		System.out.println("Enter a first value  : ");
		int a1=sc.nextInt();
		
		System.out.println("Enter a second value  :");
		int b1=sc.nextInt();
		if(a1>b1) {
			System.out.println("A is big :"+a1);
		}
		else {
			System.out.println("B is big :"+b1);
		}
		sc.close();
	}

}
