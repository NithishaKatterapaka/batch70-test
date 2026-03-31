package com.loopstatements;

import java.util.Scanner;

public class SumOf1ToN {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter N number  :");
		int n=sc.nextInt();
		int sum=0;
		for(int i=0;i<=n;i++) {
			sum +=i;
			System.out.println(sum);
		}

	}

}
