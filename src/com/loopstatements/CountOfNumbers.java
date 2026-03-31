package com.loopstatements;

import java.util.Scanner;

public class CountOfNumbers {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number  :");
		int a = sc.nextInt();
//		
		do {
			System.out.println(a);
			a = a/10;
			
		} while (a >0);

	}
}
