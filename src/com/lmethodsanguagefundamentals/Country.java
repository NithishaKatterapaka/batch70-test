package com.lmethodsanguagefundamentals;

import java.util.Scanner;

public class Country {
	static String addCountry(String name) {
		return name +"-India";
	}

	static int getYear(int year) {
		return year;
	}

	static char getGrade(char g) {
		return g;
	}

	public static void main(String[] args) {

		Scanner sc= new Scanner(System.in);
		
		System.out.println("Enter name  :");
		String name=sc.next();
		System.out.println(addCountry(name));
		
		
		System.out.println("Enter Year :");
		int year=sc.nextInt();
		System.out.println(getYear(year));
		
		
		System.out.println("Enter Grade  :");
        char g=sc.next().charAt(0);
        System.out.println(getGrade(g));
        
	}
   
	 
}
