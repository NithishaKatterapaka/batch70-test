package com.loopstatements;

import java.util.Scanner;

public class PalindromeNumber {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int num = sc.nextInt();
		int original = num;
		int reverse = 0;
		for (; num > 0; num = num / 10) {
			int digit = num % 10;
			reverse = reverse * 10 + digit;
//			System.out.println(digit);
			System.out.println(reverse);
		}
		if (original == reverse) {
			System.out.println("Entered number is Palindrom Number");
		} else {
			System.out.println("Entered number is not palindrome");
		}
		sc.close();
	}

}
