package com.operators;

import java.util.Scanner;

public class OperatorAssignment {
	int m;
	int n;

	public static void main(String[] args) {
		System.out.println("main method started");
		
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter First Number:");
		int m=sc.nextInt();
		
		System.out.println("Enter Second Number:");
		int n=sc.nextInt();
		
		System.out.println(m==n);
		System.out.println(m+=n);
//		System.out.println(m=+n);
		System.out.println(m-=n);
		System.out.println(m*=n);
		System.out.println(m/=n);
		System.out.println(m%=n);

	}

}
