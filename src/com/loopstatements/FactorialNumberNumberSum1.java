package com.loopstatements;

import java.util.Scanner;

public class FactorialNumberNumberSum1 {
	static void findFactors(int n) {
		int sum = 0;

		for (int i = 1; i <= n; i++) {
			if (n % i == 0) {
				sum = sum + i;
				System.out.println(i);
				if (sum == n) {
					System.out.println("Perfect number");
				}

			} 
		}
		System.out.println("Enter a number is not perfect number");
	}

	
	public static void main(String[] args) {
		System.out.println("Factorial numbers");
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int n=sc.nextInt();
		findFactors( n);

	}

}
