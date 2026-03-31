package com.operators;

import java.util.Scanner;
public class Compansion {

	public static void main(String[] args) {
		
		Scanner sc= new Scanner(System.in);
		
		System.out.println("Enter first number :");
		int a=sc.nextInt();
		
		System.out.println("Enter second number :");
		int b= sc.nextInt();
//		int a=3;
//		int b=4;
		
		System.out.println(a==b);
		System.out.println(a<b);
		System.out.println(a<=b);
		System.out.println(a>b);
		System.out.println(a>=b);
		
		

	}

}
