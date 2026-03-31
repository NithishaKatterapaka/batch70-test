package com.loopstatements;

import java.util.Scanner;

public class FactorialNumberSum {

	public static void main(String[] args) {
		System.out.println("Factorial Numbers");
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number  :");
		int n=sc.nextInt();
		int sum=0;
		for(int i=1;i<=n;i++) {
			if(n%i==0) {
				sum=sum+i;
				System.out.println(i);
			}
			

		}
	}

}
