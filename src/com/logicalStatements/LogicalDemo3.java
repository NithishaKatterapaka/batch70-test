package com.logicalStatements;

import java.util.Scanner;

public class LogicalDemo3 {

	public static void main(String[] args) {
		System.out.println("main method started");
		
		Scanner sc=new Scanner(System.in);
		int a;
		System.out.println("Enter a number :");
		int a1=sc.nextInt();
		if(a1%2==0) { 
			System.out.println("You given a number is even!!");
		}
//		    System.out.println("Yes its even!!");
		else {
			System.out.println("You given a number is odd!!");
		System.out.println("Yes its odd!!");
		}
		
		 sc.close();
         System.out.println("main method ended");
	}

}
