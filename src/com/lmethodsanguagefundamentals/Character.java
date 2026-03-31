package com.lmethodsanguagefundamentals;

import java.util.Scanner;

public class Character {
	static int getAscii(char c) {
		return c;
	}

	static char getCharacter(int num) {
		return (char) num;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a Character  :");
		char c = sc.next().charAt(0);
		System.out.println(getAscii(c));

		System.out.println("Enter a  Number   :");
		int num = sc.nextInt();
		System.out.println(getCharacter(num));
		
		System.out.println("ASCII Value Is      :"+getAscii(c));
		System.out.println("Character Value is  :"+getCharacter(num));

	}

}
