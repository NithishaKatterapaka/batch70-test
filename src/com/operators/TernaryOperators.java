package com.operators;

import java.util.Scanner;

public class TernaryOperators {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int num = 4;
		int num2 = 2;
				
		
		System.out.println("Enter a number  :");
		int num1 = sc.nextInt();
		
		System.out.println("Enter a number  :");
		int num3=sc.nextInt();
		
		String max=(num1>num3)? "Num1 is Maximum" :"Num3 is Maximum";
		System.out.println(max);
		
		String result= (4 % 2 == 0)? "Even Number" : "Odd number";
		System.out.println(result);

	}

}
