package com.loopstatements;

import java.util.Scanner;

public class PrimeNumber {
	static boolean isPerfect(int n) {
		boolean flag=false;
		int sum=0;
		for(int i=0;i<=n/2;i++) {
			if(n%i==0) {
				sum=sum+i;
			}
		}
		if(sum==n) {
			flag=true;
		}
		System.out.println(sum);
		return flag;
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int num=sc.nextInt();
		boolean status=isPerfect(num);
		if(status) {
			System.out.println("Enetered Number is Prime");
		}

	}

}
