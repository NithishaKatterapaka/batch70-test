package caseStudy;

import java.util.Scanner;

public class ElectionOfficer {

	public static void main(String[] args) {
		System.out.println("******Voting Info********");
		Scanner sc = new Scanner(System.in);
		int eligible = 0;
		int nonEligible = 0;
		int oldest = 0;
		int youngest = 0;

		for (int i = 1; i <= 10; i++) {

			System.out.println("Enter your age  :");
			int age = sc.nextInt();
			if (age >= 18) {
				System.out.println("Your Eligible for Voting !!");
				eligible++;

			} else if (age < 18) {
				System.out.println("Your not Eligible for Voting ");
				nonEligible++;

			}

			if (age > oldest) {
				oldest = age;
				
			}

			if (i == 1) {
				youngest = age;
				System.out.println("Your a Kid !!");

			} else if (age < youngest) {
				youngest = age;
				

			}
		}

		System.out.println("\nEligible Voters  :" + eligible);
		System.out.println("Non-eligible voters: " + nonEligible);
		System.out.println("Oldest voter age: " + oldest);
		System.out.println("Youngest voter age: " + youngest);

		sc.close();
	}

}
