package com.operators;

import java.util.Scanner;

public class OperatorsDemo1 {
	int a;
	int b;

	public static void main(String[] args) {
		System.out.println("main method started");
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter first number:");
		int a = sc.nextInt();
		
		System.out.println("Enter Second number");
		int b = sc.nextInt();
		System.out.println("The addition is:"+(a+b));
		System.out.println("the Subttraction is:"+(a-b));
		System.out.println("The multiplication:"+a*b);
		System.out.println("The division is:"+a/b);
		System.out.println("Module is:"+a%b);
		
		
	}

}
