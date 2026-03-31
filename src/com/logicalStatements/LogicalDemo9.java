package com.logicalStatements;

import java.util.Scanner;

public class LogicalDemo9 {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Your name  :");
		String a=sc.next();
		if(a==a) {
			System.out.println("Welcome to V cube Solutions");
		}else {
			System.out.println("Thank you !! visit again");
		}
		sc.close();
	}

}
