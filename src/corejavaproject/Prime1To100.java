package corejavaproject;

import java.util.Scanner;

public class Prime1To100 {
	static boolean isPrime(int n) {
		boolean status = true;
		if (n == 0 || n == 1) {
			return false;
		}
		for (int i = 2; i < n; i++) {
			if (n % i == 0) {
				status = false;
				break;
			}

		}
		return status;
	}

	public static void main(String[] args) {
		System.out.println("Main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int n = sc.nextInt();
		for (int i = 1; i <= 20; i++) {

			if (isPrime(i)) {
				System.out.print(i + " ");
			}
		}
	}

}
