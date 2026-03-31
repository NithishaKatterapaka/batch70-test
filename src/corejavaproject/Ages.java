package corejavaproject;

import java.util.Scanner;

public class Ages {

	public static void main(String[] args) {
		System.out.println("Age Info :");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Your age :");
		int age = sc.nextInt();
		if (age < 1) {
			System.out.println("You are age is Invalid");
		}else if (5>=age) {
			System.out.println("You are kid");
		} else if (age <= 12) {
			System.out.println("You are child");
		} else if (age <= 19) {
			System.out.println("You are age is Teen age");
		} else if (age <= 35) {
			System.out.println("You are young");
		} else if (age <= 59) {
			System.out.println("You are Middle Age");
		} else {
			System.out.println("Entered is age old");
		}
		
	}

}
