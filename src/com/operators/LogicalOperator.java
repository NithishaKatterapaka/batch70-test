package com.operators;

import java.util.Scanner;

public class LogicalOperator {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		int m = 5;
		int n =4;
		
	
//		System.out.println("Enter first number");
//		int m1 =sc.nextInt();
//		
//		System.out.println("Enter second number");
//		int n1 = sc.nextInt();
		
		System.out.println((m>n)||(m<n));
		System.out.println((n<m)&&(n>m));
		System.out.println(!(m==n));
	}

}
