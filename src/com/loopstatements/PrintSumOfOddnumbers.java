package com.loopstatements;

import java.util.Scanner;

public class PrintSumOfOddnumbers {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter A number ");
		int n = sc.nextInt();
		int sum = 0;
		int evenSum = 0;
		int oddCount = 0;
		int evenCount = 0;
		for (int i = 1; i <= n; i++) {
			if (i % 2 == 1) {
				sum = sum + i;
				oddCount++;

			}

			if (i % 2 == 0) {
				evenSum = evenSum + i;
				evenCount++;

			}
		}
		System.out.println("Odd sum:" + sum);
		System.out.println(sum++);
		System.out.println("Odd count:" + oddCount);
		System.out.println("Even sum:" + evenSum);
		System.out.println("Even Count:" + evenCount);

	}
}
